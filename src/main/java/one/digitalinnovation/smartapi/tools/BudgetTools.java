package one.digitalinnovation.smartapi.tools;
import one.digitalinnovation.smartapi.model.*;
import one.digitalinnovation.smartapi.repository.TransactionRepository;
import org.springframework.context.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.function.Function;

@Configuration
public class BudgetTools {
    public record RegisterRequest(String description, BigDecimal amount, String category, TransactionType type) {}
    public record SummaryRequest(String filter) {}

    @Bean
    @Description("Registra uma nova transacao financeira (INCOME ou EXPENSE)")
    public Function<RegisterRequest, String> registerTransaction(TransactionRepository repo) {
        return req -> {
            Transaction tx = repo.save(new Transaction(req.description(), req.amount(),
                    req.category() != null ? req.category() : "Geral",
                    req.type() != null ? req.type() : TransactionType.EXPENSE));
            return "Registrado: " + tx.getDescription() + " - R$ " + tx.getAmount();
        };
    }

    @Bean
    @Description("Consulta o saldo total e resume receitas e despesas")
    public Function<SummaryRequest, String> getBudgetSummary(TransactionRepository repo) {
        return req -> {
            List<Transaction> all = repo.findAll();
            BigDecimal inc = all.stream().filter(t -> t.getType() == TransactionType.INCOME).map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
            BigDecimal exp = all.stream().filter(t -> t.getType() == TransactionType.EXPENSE).map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
            return String.format("Receitas: R$ %.2f | Despesas: R$ %.2f | Saldo: R$ %.2f", inc, exp, inc.subtract(exp));
        };
    }
}
