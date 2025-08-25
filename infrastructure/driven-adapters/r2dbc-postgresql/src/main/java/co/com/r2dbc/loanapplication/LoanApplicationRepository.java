package co.com.r2dbc.loanapplication;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanApplicationRepository extends ReactiveCrudRepository<LoanApplicationEntity, Long> {
}
