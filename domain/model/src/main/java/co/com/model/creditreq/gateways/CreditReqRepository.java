package co.com.model.creditreq.gateways;

import co.com.model.creditreq.LoanApplication;
import reactor.core.publisher.Mono;

public interface CreditReqRepository {
    Mono<LoanApplication> save(LoanApplication loanApplication);
}
