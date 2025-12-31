package org.example.Exercice3;

import java.time.LocalDate;

public class Livre {
    private String titre;
    private String auteur;
    private LocalDate datePublication;
    private String isbn;

    public Livre(String titre, String auteur, LocalDate datePublication, String isbn) {
        if (titre == null || titre.isEmpty()) throw new IllegalArgumentException("Titre invalide");
        if (auteur == null || auteur.isEmpty()) throw new IllegalArgumentException("Auteur invalide");
        if (isbn == null || isbn.isEmpty()) throw new IllegalArgumentException("ISBN invalide");
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        setDatePublication(datePublication); // validation via setter
    }

    // Getters
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public LocalDate getDatePublication() { return datePublication; }
    public String getIsbn() { return isbn; }

    // Setter avec validation
    public void setDatePublication(LocalDate datePublication) {
        validateDatePublication(datePublication);
        this.datePublication = datePublication;
    }

    // ✅ Méthode de validation
    private void validateDatePublication(LocalDate date) {
        int annee = date.getYear();
        int currentYear = LocalDate.now().getYear();
        if (annee < 1000 || annee > currentYear) {
            throw new IllegalArgumentException("Date de publication invalide : " + date);
        }
    }

    // Égalité et hashcode pour comparaison
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Livre)) return false;
        Livre livre = (Livre) o;
        return titre.equals(livre.titre) &&
                auteur.equals(livre.auteur) &&
                datePublication.equals(livre.datePublication) &&
                isbn.equals(livre.isbn);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(titre, auteur, datePublication, isbn);
    }
}
