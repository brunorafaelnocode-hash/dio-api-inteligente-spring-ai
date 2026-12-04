package one.digitalinnovation.smartapi.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private BigDecimal amount;
    private String category;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Transaction() {}
    public Transaction(String description, BigDecimal amount, String category, TransactionType type) {
        this.description = description; this.amount = amount; this.category = category; this.type = type;
    }
    public Long getId() { return id; }
    public String getDescription() { return description; }
    public BigDecimal getAmount() { return amount; }
    public String getCategory() { return category; }
    public TransactionType getType() { return type; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
