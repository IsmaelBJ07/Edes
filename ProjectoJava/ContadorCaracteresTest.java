import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContadorCaracteresTest {

    @Test
    public void testContarCaracteres() {
        assertEquals(3, ContadorCaracteres.contarCaracteres("banana", 'a'));
    }

    @Test
    public void testSinCoincidencias() {
        assertEquals(0, ContadorCaracteres.contarCaracteres("hola", 'z'));
    }
}
