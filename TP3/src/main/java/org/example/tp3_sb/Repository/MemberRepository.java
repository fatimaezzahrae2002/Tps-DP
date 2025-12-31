package org.example.tp3_sb.Repository;
import org.example.tp3_sb.Model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
    // Ajoutez des méthodes personnalisées si nécessaire
}