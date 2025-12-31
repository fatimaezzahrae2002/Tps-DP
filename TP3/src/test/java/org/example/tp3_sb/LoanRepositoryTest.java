package org.example.tp3_sb;

import org.example.tp3_sb.Model.Loan;
import org.example.tp3_sb.Repository.LoanRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class LoanRepositoryTest {

    @Autowired
    private LoanRepository loanRepository;

    @Test
    void testSaveAndFindLoan() {
        Loan loan = new Loan();
        loan.setLoanDate(LocalDate.now());
        loan.setReturnDate(LocalDate.now().plusDays(7));

        Loan savedLoan = loanRepository.save(loan);
        Optional<Loan> foundLoan = loanRepository.findById(savedLoan.getId());

        assertThat(foundLoan).isPresent();
        assertThat(foundLoan.get().getReturnDate()).isEqualTo(LocalDate.now().plusDays(7));
    }
}
