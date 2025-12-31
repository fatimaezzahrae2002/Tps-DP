package org.example.tp3_sb;

import org.example.tp3_sb.Model.Member;
import org.example.tp3_sb.Repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class MemberRepositoryTest {

    @Autowired
    private MemberRepository memberRepository;

    @Test
    void testSaveAndFindMember() {
        Member member = new Member();
        member.setName("Alice");
        member.setAddress("123 Street");
        member.setPhoneNumber("0123456789");

        Member savedMember = memberRepository.save(member);
        Optional<Member> foundMember = memberRepository.findById(savedMember.getId());

        assertThat(foundMember).isPresent();
        assertThat(foundMember.get().getName()).isEqualTo("Alice");
    }
}
