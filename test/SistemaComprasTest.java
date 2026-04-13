import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SistemaComprasTest {

    @Test
    public void deveSerMesmaInstancia() {

        SistemaCompras s1 = SistemaCompras.getInstance();
        SistemaCompras s2 = SistemaCompras.getInstance();

        assertSame(s1, s2);
    }

    @Test
    public void deveAdicionarCompra() {

        SistemaCompras sistema = SistemaCompras.getInstance();
        sistema.getCompras().clear();

        sistema.adicionar("Compra 1");

        assertEquals(1, sistema.getCompras().size());
    }
}