package Exercice5.Part2;
import org.example.Exercice5.Part1.FileManager;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class FileManagerTest {

    private final FileManager fileManager = new FileManager();

    @Test
    void testReadFileSuccess() throws IOException {
        // Création d'un fichier temporaire
        Path tempFile = Files.createTempFile("testFile", ".txt");
        String expectedContent = "Contenu de test";
        Files.writeString(tempFile, expectedContent);

        // Test de lecture
        String actualContent = fileManager.readFile(tempFile.toString());
        assertEquals(expectedContent, actualContent);

        // Nettoyage
        Files.deleteIfExists(tempFile);
    }

    @Test
    void testReadFileNotFound() {
        String fakePath = "fichier_inexistant.txt";

        IOException exception = assertThrows(IOException.class, () -> {
            fileManager.readFile(fakePath);
        });

        assertTrue(exception.getMessage().contains("n'existe pas"));
    }
}
