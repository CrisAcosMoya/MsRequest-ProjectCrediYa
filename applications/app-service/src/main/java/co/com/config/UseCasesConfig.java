package co.com.config;

import co.com.model.creditreq.gateways.CreditReqRepository;
import co.com.usecase.loanapplication.LoanApplicationUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(basePackages = "co.com.usecase",
        includeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "^.+UseCase$")
        },
        useDefaultFilters = false)
public class UseCasesConfig {

    @Bean
    public LoanApplicationUseCase loanApplicationUseCase(CreditReqRepository creditReqRepository) {
        return new LoanApplicationUseCase(creditReqRepository);
    }
}
