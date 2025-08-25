package co.com.r2dbc.loanapplication;

import co.com.r2dbc.exceptions.ValidationException;
import io.r2dbc.spi.Row;
import io.r2dbc.spi.RowMetadata;
import lombok.RequiredArgsConstructor;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Repository
@RequiredArgsConstructor
public class LoanApplicationNativeRepository {

    private final DatabaseClient databaseClient;

    /**
     * Ejecuta SELECT por client_document y si no existe inserta la solicitud.
     * TODO: si tu tabla tiene unique sobre client+loanType o similar, ajusta la validación.
     */
    @Transactional
    public Mono<LoanApplicationEntity> saveSolicitudIfNotExists(LoanApplicationEntity entity) {
        final String selectSql = "SELECT id, client_document, loan_type, amount, term, status " +
                "FROM loan_applications WHERE client_document = :clientDocument AND loan_type = :loanType";

        final String insertSql = "INSERT INTO loan_applications (client_document, loan_type, amount, term, status, created_at) " +
                "VALUES (:clientDocument, :loanType, :amount, :term, :status, :createdAt) " +
                "RETURNING id, client_document, loan_type, amount, term, status";

        // Consulta para verificar existencia
        Mono<LoanApplicationEntity> selectMono = databaseClient.sql(selectSql)
                .bind("clientDocument", entity.getClientDocument())
                .bind("loanType", entity.getLoanType())
                .map(this::mapRowToEntity)
                .one();

        // Inserción (si no existe)
        Mono<LoanApplicationEntity> insertMono = databaseClient.sql(insertSql)
                .bind("clientDocument", entity.getClientDocument())
                .bind("loanType", entity.getLoanType())
                .bind("amount", entity.getAmount())
                .bind("term", entity.getTerm())
                .bind("status", entity.getStatus())
                .bind("createdAt", LocalDateTime.now())
                .map(this::mapRowToEntity)
                .one();

        return selectMono
                .flatMap(existing -> Mono.<LoanApplicationEntity>error(
                        new ValidationException("Ya existe una solicitud similar para este cliente y tipo de préstamo.")))
                .switchIfEmpty(insertMono);
    }

    private LoanApplicationEntity mapRowToEntity(Row row, RowMetadata meta) {
        LoanApplicationEntity e = new LoanApplicationEntity();
        e.setId(row.get("id", Integer.class));
        e.setClientDocument(row.get("client_document", String.class));
        e.setLoanType(row.get("loan_type", String.class));
        e.setAmount(row.get("amount", Long.class));
        e.setTerm(row.get("term", Integer.class));
        e.setStatus(row.get("status", String.class));
        return e;
    }
}
