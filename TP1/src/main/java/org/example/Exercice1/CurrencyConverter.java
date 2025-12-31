package org.example.Exercice1;

public class CurrencyConverter {
    private ExchangeRate exchangeRate;

    public CurrencyConverter(ExchangeRate exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public double madToEur(double mad) {
        if (mad < 0) throw new IllegalArgumentException("Montant négatif");
        return mad * exchangeRate.getMadToEurRate();
    }

    public double eurToMad(double eur) {
        if (eur < 0) throw new IllegalArgumentException("Montant négatif");
        return eur * exchangeRate.getEurToMadRate();
    }
}