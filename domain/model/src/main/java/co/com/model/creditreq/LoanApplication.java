package co.com.model.creditreq;
import lombok.*;



@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanApplication {

    private Integer id;
    private String clientDocument;
    private String loanType;
    private Long amount;
    private Integer term;
    private String status;
}
