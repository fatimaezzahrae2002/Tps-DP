package org.example.tp3_sb.Repository;
import org.example.tp3_sb.Model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    // Ajoutez des méthodes personnalisées si nécessaire
}