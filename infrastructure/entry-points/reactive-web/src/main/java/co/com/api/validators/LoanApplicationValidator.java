package co.com.api.validators;

import co.com.api.dto.CodeError;
import co.com.api.dto.LoanApplicationRequest;
import co.com.constants.Constants;
import co.com.model.creditreq.LoanApplication;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class LoanApplicationValidator {

    public Mono<ValidationResult<LoanApplication>> validateAndMap(LoanApplicationRequest req) {
        log.trace("SolicitudValidator.validateAndMap - inicio");
        return Mono.just(req)
                .map(request -> {
                    if (request.getClientDocument() == null || request.getClientDocument().trim().isEmpty()) {
                        return ValidationResult.<LoanApplication>invalid(new CodeError(Constants.ErrorCodes.VALIDATION,
                                Constants.Messages.CLIENT_DOCUMENT_REQUIRED));
                    }
                    if (request.getAmount() == null || request.getAmount() <= 0) {
                        return ValidationResult.<LoanApplication>invalid(new CodeError(Constants.ErrorCodes.VALIDATION,
                                Constants.Messages.AMOUNT_REQUIRED));
                    }
                    if (request.getTerm() == null || request.getTerm() <= 0) {
                        return ValidationResult.<LoanApplication>invalid(new CodeError(Constants.ErrorCodes.VALIDATION,
                                Constants.Messages.TERM_REQUIRED));
                    }
                    // Validate loan type is among known
                    String lt = (request.getLoanType() != null) ? request.getLoanType().trim().toUpperCase() : "";
                    if (!(Constants.LoanTypes.FREE_INVESTMENT.equals(lt) ||
                            Constants.LoanTypes.VEHICLE.equals(lt) ||
                            Constants.LoanTypes.MORTGAGE.equals(lt)  ||
                            Constants.LoanTypes.STUDY.equals(lt))) {
                        return ValidationResult.<LoanApplication>invalid(new CodeError(Constants.ErrorCodes.VALIDATION,
                                Constants.Messages.LOANTYPE_INVALID));
                    }

                    // Map to domain with initial status
                    LoanApplication domain = LoanApplication.builder()
                            .clientDocument(request.getClientDocument().trim())
                            .loanType(lt)
                            .amount(request.getAmount())
                            .term(request.getTerm())
                            .status("Pendiente de revisión")
                            .build();

                    return ValidationResult.<LoanApplication>valid(domain);
                })
                .doOnSuccess(vr -> {
                    if (vr.isValid()) {
                        log.debug("SolicitudValidator: válido para documento={}", vr.getData().getClientDocument());
                    } else {
                        Object err = vr.getError();
                        String msg = (err instanceof CodeError) ? ((CodeError) err).getMessage() : String.valueOf(err);
                        log.warn("SolicitudValidator - validación fallida: {}", msg);
                    }
                });
    }
}
