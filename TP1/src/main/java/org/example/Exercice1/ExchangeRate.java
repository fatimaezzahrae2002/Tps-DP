package org.example.Exercice1;

// ExchangeRate.java
public class ExchangeRate {
    private double madToEurRate;
    private double eurToMadRate;

    public ExchangeRate(double madToEurRate, double eurToMadRate) {
        setMadToEurRate(madToEurRate);
        setEurToMadRate(eurToMadRate);
    }

    public double getMadToEurRate() {
        return madToEurRate;
    }

    public void setMadToEurRate(double madToEurRate) {
        if (madToEurRate <= 0) throw new IllegalArgumentException("Taux invalide");
        this.madToEurRate = madToEurRate;
    }

    public double getEurToMadRate() {
        return eurToMadRate;
    }

    public void setEurToMadRate(double eurToMadRate) {
        if (eurToMadRate <= 0) throw new IllegalArgumentException("Taux invalide");
        this.eurToMadRate = eurToMadRate;
    }
}


