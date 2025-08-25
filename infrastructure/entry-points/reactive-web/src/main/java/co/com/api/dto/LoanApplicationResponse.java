package co.com.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoanApplicationResponse {

    private Integer id;

    private String clientDocument;

    private String loanType;

    private Long amount;

    private Integer term;

    private String status; // e.g., "Pendiente de revisión"
}
