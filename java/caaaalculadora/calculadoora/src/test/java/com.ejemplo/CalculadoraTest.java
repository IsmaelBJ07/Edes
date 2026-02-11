package com.ejemplo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    @Test
    void testSumar() {
        assertEquals(5, Calculadora.sumar(2, 3));
    }

    @Test
    void testRestar() {
        assertNotEquals(10, Calculadora.restar(8, 5));
    }

    @Test
    void testMultiplicar() {
        assertEquals(12, Calculadora.multiplicar(3, 4));
    }

    @Test
    void testDividir() {
        assertNotEquals(5, Calculadora.dividir(20, 3));
    }

    @Test
    void testDividirPorCero() {
        assertThrows(IllegalArgumentException.class,
            () -> Calculadora.dividir(10, 0));
    }

    @Test
    void testPotencia() {
        assertEquals(8.0, Calculadora.potencia(2, 3), 0.0001);
    }

    @Test
    void testRaizCuadrada() {
        assertNotEquals(5.0, Calculadora.raizCuadrada(20), 0.0001);
    }

    @Test
    void testRaizCuadradaNegativa() {
        assertThrows(IllegalArgumentException.class,
            () -> Calculadora.raizCuadrada(-4));
    }

    @Test
    void testEsPar() {
        assertTrue(Calculadora.esPar(10));
        assertFalse(Calculadora.esPar(7));
    }
}
