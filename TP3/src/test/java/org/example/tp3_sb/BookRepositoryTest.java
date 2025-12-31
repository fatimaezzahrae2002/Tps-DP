package org.example.tp3_sb;

import org.example.tp3_sb.Model.Book;
import org.example.tp3_sb.Repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    void testSaveAndFindBook() {
        Book book = new Book();
        book.setTitle("Spring Boot Guide");
        book.setAuthor("John Doe");
        book.setGenre("Tech");

        Book savedBook = bookRepository.save(book);

        Optional<Book> foundBook = bookRepository.findById(savedBook.getId());
        assertThat(foundBook).isPresent();
        assertThat(foundBook.get().getTitle()).isEqualTo("Spring Boot Guide");
    }

    @Test
    void testDeleteBook() {
        Book book = new Book();
        book.setTitle("Test Book");
        Book savedBook = bookRepository.save(book);

        bookRepository.deleteById(savedBook.getId());
        assertThat(bookRepository.findById(savedBook.getId())).isEmpty();
    }
}
