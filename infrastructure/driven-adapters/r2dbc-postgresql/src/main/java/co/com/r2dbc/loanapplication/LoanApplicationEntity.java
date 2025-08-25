package co.com.r2dbc.loanapplication;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("loan_applications")
public class LoanApplicationEntity {

    @Id
    private Integer id;

    private String clientDocument;

    private String loanType;

    private Long amount;

    private Integer term;

    private String status;
}
