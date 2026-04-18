import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class CompteBancariTest {
    private CompteBancari compte;

    @BeforeEach
    void setUp() {
        compte = new CompteBancari("Joan", "ES1234", 100.0);
    }

    @Test
    void testIngressar() {
        compte.ingressar(50.0);
        assertEquals(150.0, compte.getSaldo(), 0.01);
    }

    @Test
    void testRetirarMassa() {
        assertThrows(IllegalArgumentException.class, () -> compte.retirar(200.0));
    }
}