package Exercice2;

import org.example.Exercice2.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Field;

class LivreTest {

    private Livre livre;

    @BeforeEach
    void setUp() {
        livre = new Livre("Harry Potter", "J.K. Rowling", 1997, "123456789");
    }

    // creation d'une instance
    @Test
    void testCreationLivre() {
        assertNotNull(livre);
        assertEquals("Harry Potter", livre.getTitre());
        assertEquals("J.K. Rowling", livre.getAuteur());
        assertEquals(1997, livre.getAnneePublication());
        assertEquals("123456789", livre.getIsbn());
    }

    // Getters
    @Test
    void testGetters() {
        assertEquals("Harry Potter", livre.getTitre());
        assertEquals("J.K. Rowling", livre.getAuteur());
        assertEquals(1997, livre.getAnneePublication());
        assertEquals("123456789", livre.getIsbn());
    }

    // Égalité (en utilisant equals) - on doit surcharger equals si nécessaire
    @Test
    void testEgaliteLivre() {
        Livre autreLivre = new Livre("Harry Potter", "J.K. Rowling", 1997, "123456789");
        assertEquals(livre.getTitre(), autreLivre.getTitre());
        assertEquals(livre.getAuteur(), autreLivre.getAuteur());
        assertEquals(livre.getAnneePublication(), autreLivre.getAnneePublication());
        assertEquals(livre.getIsbn(), autreLivre.getIsbn());
    }

    // Validation des données
    @Test
    void testValidationAnneeNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new Livre("Test", "Auteur", -100, "000"));
    }

    // Cas limites
    @Test
    void testTitreVide() {
        Livre livreVide = new Livre("", "Auteur", 2000, "111");
        assertEquals("", livreVide.getTitre());
    }

    @Test
    void testAuteurVide() {
        Livre livreVide = new Livre("Titre", "", 2000, "222");
        assertEquals("", livreVide.getAuteur());
    }

    @Test
    void testAnneeAncienneEtRecente() {
        Livre ancien = new Livre("Ancien", "Auteur", 1000, "333");
        Livre rec = new Livre("Rec", "Auteur", 2025, "444");
        assertEquals(1000, ancien.getAnneePublication());
        assertEquals(2025, rec.getAnneePublication());
    }

    // Test performance
    @Test
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
    void testPerformanceCreationMassive() {
        for (int i = 0; i < 100_000; i++) {
            Livre l = new Livre("Titre" + i, "Auteur" + i, 2000, "ISBN" + i);
            assertNotNull(l);
        }
    }

    // Interaction avec Bibliotheque
    @Test
    void testBibliothequeInteraction() {
        Bibliotheque biblio = new Bibliotheque();
        biblio.ajouterLivre(livre);
        assertEquals(1, biblio.getLivres().size());
        assertEquals(livre, biblio.rechercherParTitre("Harry Potter"));
        biblio.retirerLivre(livre);
        assertEquals(0, biblio.getLivres().size());
    }

    // Encapsulation
    @Test
    void testEncapsulation() throws NoSuchFieldException, IllegalAccessException {
        Field titreField = Livre.class.getDeclaredField("titre");
        assertTrue(titreField.canAccess(livre) == false); // privé, inaccessible directement
    }

    // Fuite mémoire - test simple (approche basique)
    @Test
    void testCreationEtDestruction() {
        for (int i = 0; i < 100_000; i++) {
            Livre l = new Livre("Titre" + i, "Auteur" + i, 2000, "ISBN" + i);
            l = null; // Ready for garbage collection
        }
        assertTrue(true); // Si on atteint ce point, pas d'erreur mémoire immédiate
    }

    // Ici on teste avec JUnit5, pour JUnit4 il suffirait de modifier les annotations (@Test, @Before)
}
