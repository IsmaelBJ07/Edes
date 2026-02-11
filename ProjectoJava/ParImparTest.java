import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ParImparTest {

    @Test
    public void testNumeroPar() {
        assertTrue(ParImpar.esPar(4));
    }

    @Test
    public void testNumeroImpar() {
        assertFalse(ParImpar.esPar(7));
    }
}
