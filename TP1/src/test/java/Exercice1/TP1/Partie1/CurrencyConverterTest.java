package Exercice1.TP1.Partie1;

import org.example.Exercice1.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CurrencyConverterTest {

    private ExchangeRate rate;
    private CurrencyConverter converter;

    @BeforeEach
    void setUp() {
        rate = new ExchangeRate(0.09, 11.11);
        converter = new CurrencyConverter(rate);
    }

    // ====== Tests CurrencyConverter ======

    @Test
    void testMadToEur_zero() {
        assertEquals(0, converter.madToEur(0));
    }

    @Test
    void testEurToMad_zero() {
        assertEquals(0, converter.eurToMad(0));
    }

    @Test
    void testMadToEur_positive() {
        double mad = 100;
        double expected = mad * rate.getMadToEurRate();
        assertEquals(expected, converter.madToEur(mad));
    }

    @Test
    void testEurToMad_positive() {
        double eur = 50;
        double expected = eur * rate.getEurToMadRate();
        assertEquals(expected, converter.eurToMad(eur));
    }

    @Test
    void testMadToEur_negative() {
        assertThrows(IllegalArgumentException.class, () -> converter.madToEur(-10));
    }

    @Test
    void testEurToMad_negative() {
        assertThrows(IllegalArgumentException.class, () -> converter.eurToMad(-5));
    }

    @Test
    void testRandomConversion() {
        double mad = 123.45;
        double eur = converter.madToEur(mad);
        assertEquals(mad * 0.09, eur);

        double backToMad = converter.eurToMad(eur);
        assertEquals(eur * 11.11, backToMad);
    }

    // ====== Tests ExchangeRate ======

    @Test
    void testGetters() {
        assertEquals(0.09, rate.getMadToEurRate());
        assertEquals(11.11, rate.getEurToMadRate());
    }

    @Test
    void testSetters_valid() {
        rate.setMadToEurRate(0.1);
        rate.setEurToMadRate(10.0);
        assertEquals(0.1, rate.getMadToEurRate());
        assertEquals(10.0, rate.getEurToMadRate());
    }

    @Test
    void testSetters_invalid() {
        assertThrows(IllegalArgumentException.class, () -> rate.setMadToEurRate(0));
        assertThrows(IllegalArgumentException.class, () -> rate.setEurToMadRate(-5));
    }

    @Test
    void testConstructor_invalid() {
        assertThrows(IllegalArgumentException.class, () -> new ExchangeRate(0, 10));
        assertThrows(IllegalArgumentException.class, () -> new ExchangeRate(0.09, -1));
    }
}
