package co.com.r2dbc.loanapplication;

import co.com.model.creditreq.LoanApplication;
import co.com.model.creditreq.gateways.CreditReqRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class LoanApplicationRepositoryAdapter implements CreditReqRepository {

    private final LoanApplicationNativeRepository nativeRepository;
    private final LoanApplicationRepository loanApplicationRepository;

    @Override
    public Mono<LoanApplication> save(LoanApplication solicitud) {
        log.trace("SolicitudRepositoryAdapter.save - inicio: {}", solicitud.getClientDocument());
        LoanApplicationEntity entity = toEntity(solicitud);
        return nativeRepository.saveSolicitudIfNotExists(entity)
                .map(this::toDomain)
                .doOnSuccess(s -> log.info("Solicitud guardada para documento={}", s.getClientDocument()))
                .doOnError(e -> log.warn("SolicitudRepositoryAdapter - error: {}", e.getMessage(), e));
    }

    private LoanApplicationEntity toEntity(LoanApplication s) {
        LoanApplicationEntity e = new LoanApplicationEntity();
        e.setClientDocument(s.getClientDocument());
        e.setLoanType(s.getLoanType());
        e.setAmount(s.getAmount());
        e.setTerm(s.getTerm());
        e.setStatus(s.getStatus());
        return e;
    }

    private LoanApplication toDomain(LoanApplicationEntity e) {
        return LoanApplication.builder()
                .id(e.getId())
                .clientDocument(e.getClientDocument())
                .loanType(e.getLoanType())
                .amount(e.getAmount())
                .term(e.getTerm())
                .status(e.getStatus())
                .build();
    }
}
