/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testcalculadora;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class Testcalculadora 
  
{
    public class CalculadoraTest {

    // ===== EJERCICIO 1 =====

    @Test
    void testSumarAssertEquals() {
        assertEquals(5, Calculadora.sumar(2, 3));
    }

    @Test
    void testRestarAssertNotEquals() {
        assertNotEquals(10, Calculadora.restar(8, 5));
    }

    @Test
    void testMultiplicarAssertEquals() {
        assertEquals(12, Calculadora.multiplicar(3, 4));
    }

    @Test
    void testDividirAssertNotEquals() {
        assertNotEquals(5, Calculadora.dividir(20, 3));
    }

    @Test
    void testDividirPorCero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Calculadora.dividir(10, 0);
        });
    }

    // ===== EJERCICIO 2 =====

    @Test
    void testPotenciaAssertEqualsDelta() {
        assertEquals(8.0, Calculadora.potencia(2, 3), 0.0001);
    }

    @Test
    void testRaizCuadradaAssertNotEqualsDelta() {
        assertNotEquals(5.0, Calculadora.raizCuadrada(20), 0.0001);
    }

    @Test
    void testRaizCuadradaNegativa() {
        assertThrows(IllegalArgumentException.class, () -> {
            Calculadora.raizCuadrada(-4);
        });
    }

    @Test
    void testEsPar() {
        assertTrue(Calculadora.esPar(10));
        assertFalse(Calculadora.esPar(7));
    }
}
}