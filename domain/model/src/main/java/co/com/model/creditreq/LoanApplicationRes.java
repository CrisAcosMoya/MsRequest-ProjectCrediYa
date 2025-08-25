package co.com.model.creditreq;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanApplicationRes {
    private Integer id;
    private String clientDocument;
    private String loanType;
    private Long amount;
    private Integer term;
    private String status;
}
