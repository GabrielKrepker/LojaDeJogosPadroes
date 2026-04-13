import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JogoTest {

    @Test
    public void deveCriarJogoDigital() {
        Compra compra = Compra.criarCompra("digital", "playstation");

        assertTrue(compra.getDescricao().contains("Digital"));
        assertEquals(100.0, compra.getPreco());
    }

    @Test
    public void deveCriarJogoFisico() {
        Compra compra = Compra.criarCompra("fisico", "xbox");

        assertTrue(compra.getDescricao().contains("Físico"));
        assertEquals(150.0, compra.getPreco());
    }
}