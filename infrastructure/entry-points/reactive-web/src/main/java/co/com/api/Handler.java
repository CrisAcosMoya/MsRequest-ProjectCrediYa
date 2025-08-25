package co.com.api;

import co.com.api.dto.CodeError;
import co.com.api.dto.LoanApplicationRequest;
import co.com.api.dto.LoanApplicationResponse;
import co.com.api.validators.LoanApplicationValidator;
import co.com.constants.Constants;
import co.com.model.creditreq.LoanApplication;
import co.com.r2dbc.exceptions.ValidationException;
import co.com.usecase.loanapplication.LoanApplicationUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class Handler {

    private final LoanApplicationUseCase loanApplicationUseCase;
    private final LoanApplicationValidator validator;

    public Mono<ServerResponse> createRequest(ServerRequest serverRequest) {
        log.trace("Entrando a handler.createSolicitud");
        return serverRequest.bodyToMono(LoanApplicationRequest.class)
                .doOnSubscribe(s -> log.info("Request POST /api/v1/solicitud - iniciada"))
                .doOnNext(req -> log.debug("Request recibida: {}", req))
                .flatMap(validator::validateAndMap) // Mono<ValidationResult<Solicitud>>
                .flatMap(validationResult -> {
                    if (!validationResult.isValid()) {
                        CodeError err = (CodeError) validationResult.getError();
                        return ServerResponse.badRequest()
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(err);
                    }
                    // válido -> invocar usecase
                    LoanApplication domain = validationResult.getData();
                    return loanApplicationUseCase.register(domain)
                            .flatMap(res -> {
                                LoanApplicationResponse response = new LoanApplicationResponse(
                                        res.getId(),
                                        res.getClientDocument(),
                                        res.getLoanType(),
                                        res.getAmount(),
                                        res.getTerm(),
                                        res.getStatus()
                                );
                                return ServerResponse.created(serverRequest.uri())
                                        .contentType(MediaType.APPLICATION_JSON)
                                        .bodyValue(response);
                            });
                })
                .onErrorResume(ex -> {
                    log.error("createSolicitud - error: {}", ex.getMessage(), ex);
                    if (ex instanceof ValidationException) {
                        CodeError apiError = new CodeError(Constants.ErrorCodes.VALIDATION, ex.getMessage());
                        return ServerResponse.badRequest().contentType(MediaType.APPLICATION_JSON).bodyValue(apiError);
                    }
                    // fallback genérico
                    CodeError internal = new CodeError(Constants.ErrorCodes.INTERNAL, Constants.Messages.INTERNAL_ERROR);
                    return ServerResponse.status(500).contentType(MediaType.APPLICATION_JSON).bodyValue(internal);
                });
    }
}
