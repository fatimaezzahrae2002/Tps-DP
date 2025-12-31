package org.example.Exercice2;

public class Main {
    public static void main(String[] args) {
        // Création de livres
        Livre livre1 = new Livre("Harry Potter", "J.K. Rowling", 1997, "123456789");
        Livre livre2 = new Livre("1984", "George Orwell", 1949, "987654321");

        // Création de la Bibliotheque
        Bibliotheque Bibliotheque = new Bibliotheque();

        // Ajout de livres à la Bibliotheque
        Bibliotheque.ajouterLivre(livre1);
        Bibliotheque.ajouterLivre(livre2);

        // Recherche de livres par titre
        Livre livreRecherche = Bibliotheque.rechercherParTitre("Harry Potter");
        if (livreRecherche != null) {
            System.out.println("Livre trouvé : " + livreRecherche.getTitre());
        } else {
            System.out.println("Livre non trouvé.");
        }
    }
}