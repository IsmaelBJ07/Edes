import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    // ===== EJERCICIO 1 =====

    @Test
    public void testSumarAssertEquals() {
        assertEquals(5, Calculadora.sumar(2, 3));
    }

    @Test
    public void testRestarAssertNotEquals() {
        assertNotEquals(10, Calculadora.restar(8, 5));
    }

    @Test
    public void testMultiplicarAssertEquals() {
        assertEquals(12, Calculadora.multiplicar(3, 4));
    }

    @Test
    public void testDividirAssertNotEquals() {
        assertNotEquals(5, Calculadora.dividir(20, 3));
    }

    @Test
    public void testDividirPorCero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Calculadora.dividir(10, 0);
        });
    }

    // ===== EJERCICIO 2 =====

    @Test
    public void testPotenciaAssertEqualsDelta() {
        assertEquals(8.0, Calculadora.potencia(2, 3), 0.0001);
    }

    @Test
    public void testRaizCuadradaAssertNotEqualsDelta() {
        assertNotEquals(5.0, Calculadora.raizCuadrada(20), 0.0001);
    }

    @Test
    public void testRaizCuadradaNegativa() {
        assertThrows(IllegalArgumentException.class, () -> {
            Calculadora.raizCuadrada(-4);
        });
    }

    @Test
    public void testEsPar() {
        assertTrue(Calculadora.esPar(10));
        assertFalse(Calculadora.esPar(7));
    }
}