package Exercice3;
import org.example.Exercice3.Livre;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.time.LocalDate;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class LivreTest {

    private Livre livre;

    @BeforeEach
    void setUp() {
        livre = new Livre("Harry Potter", "J.K. Rowling", LocalDate.of(1997, 6, 26), "123456789");
    }

    // Création et getters
    @Test
    void testCreationLivre() {
        assertNotNull(livre);
        assertEquals("Harry Potter", livre.getTitre());
        assertEquals("J.K. Rowling", livre.getAuteur());
        assertEquals(LocalDate.of(1997, 6, 26), livre.getDatePublication());
        assertEquals("123456789", livre.getIsbn());
    }

    // Validation de date de publication
    @Test
    void testDatePublicationValide() {
        Livre validLivre = new Livre("Livre", "Auteur", LocalDate.of(1500, 1, 1), "ISBN1");
        assertEquals(LocalDate.of(1500, 1, 1), validLivre.getDatePublication());
    }

    @Test
    void testDatePublicationInvalideTropAncienne() {
        assertThrows(IllegalArgumentException.class,
                () -> new Livre("Livre", "Auteur", LocalDate.of(500, 1, 1), "ISBN2"));
    }

    @Test
    void testDatePublicationInvalideFuture() {
        int nextYear = LocalDate.now().getYear() + 1;
        assertThrows(IllegalArgumentException.class,
                () -> new Livre("Livre", "Auteur", LocalDate.of(nextYear, 1, 1), "ISBN3"));
    }

    // Cas limites
    @Test
    void testDatePublicationLimites() {
        int currentYear = LocalDate.now().getYear();
        Livre debutPlage = new Livre("Debut", "Auteur", LocalDate.of(1000, 1, 1), "ISBN4");
        Livre finPlage = new Livre("Fin", "Auteur", LocalDate.of(currentYear, 12, 31), "ISBN5");
        assertEquals(1000, debutPlage.getDatePublication().getYear());
        assertEquals(currentYear, finPlage.getDatePublication().getYear());
    }

    // Test égalité
    @Test
    void testEgaliteLivre() {
        Livre autreLivre = new Livre("Harry Potter", "J.K. Rowling", LocalDate.of(1997, 6, 26), "123456789");
        assertEquals(livre, autreLivre);
    }

    // Test performance
    @Test
    @Timeout(value = 1000, unit = TimeUnit.MILLISECONDS)
    void testPerformanceCreationMassive() {
        for (int i = 0; i < 100_000; i++) {
            Livre l = new Livre("Titre" + i, "Auteur" + i, LocalDate.of(2000, 1, 1), "ISBN" + i);
            assertNotNull(l);
        }
    }

    // Tests exceptions
    @Test
    void testSetterDatePublicationInvalide() {
        assertThrows(IllegalArgumentException.class,
                () -> livre.setDatePublication(LocalDate.of(999, 12, 31)));
    }
}
