import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PositivoTest {

    @Test
    public void testNumeroPositivo() {
        assertTrue(Positivo.esPositivo(5));
    }

    @Test
    public void testNumeroCero() {
        assertFalse(Positivo.esPositivo(0));
    }

    @Test
    public void testNumeroNegativo() {
        assertFalse(Positivo.esPositivo(-3));
    }
}
