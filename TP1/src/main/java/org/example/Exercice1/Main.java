package org.example.Exercice1;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        CurrencyConverter converter = new CurrencyConverter(rate);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Choisissez l'option : 1. MAD -> EUR, 2. EUR -> MAD");
        int option = scanner.nextInt();
        System.out.println("Entrez le montant :");
        double montant = scanner.nextDouble();

        double result = 0;

        switch (option) {
            case 1 -> result = converter.madToEur(montant);
            case 2 -> result = converter.eurToMad(montant);
            default -> System.out.println("Option invalide");
        }
        System.out.println("Résultat : " + result);
    }

}
