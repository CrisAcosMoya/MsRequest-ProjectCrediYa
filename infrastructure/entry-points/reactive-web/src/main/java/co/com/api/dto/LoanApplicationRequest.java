package co.com.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanApplicationRequest {

    private String clientDocument;

    private String loanType;

    private Long amount;

    private Integer term;
}
