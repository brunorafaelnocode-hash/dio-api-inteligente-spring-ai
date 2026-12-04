package one.digitalinnovation.smartapi.repository;
import one.digitalinnovation.smartapi.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {}
