package co.com.usecase.loanapplication;

import co.com.model.creditreq.LoanApplication;
import co.com.model.creditreq.LoanApplicationRes;
import co.com.model.creditreq.gateways.CreditReqRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class LoanApplicationUseCase {

    private final CreditReqRepository creditReqRepository;

    public Mono<LoanApplicationRes> register(LoanApplication loanApplication) {
        return creditReqRepository.save(loanApplication)
                .map(saved -> new LoanApplicationRes(
                        saved.getId(),
                        saved.getClientDocument(),
                        saved.getLoanType(),
                        saved.getAmount(),
                        saved.getTerm(),
                        saved.getStatus()
                ));
    }
}
