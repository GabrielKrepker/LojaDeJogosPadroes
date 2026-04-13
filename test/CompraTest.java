import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompraTest {

    @Test
    public void deveCriarDigitalPlaystation() {

        Compra compra = Compra.criarCompra("digital", "playstation");

        assertEquals("Jogo Digital - Playstation", compra.getDescricao());
    }

    @Test
    public void deveCriarFisicoXbox() {

        Compra compra = Compra.criarCompra("fisico", "xbox");

        assertEquals("Jogo Físico - Xbox", compra.getDescricao());
    }

    @Test
    public void deveCriarTodasCombinacoes() {

        Compra c1 = Compra.criarCompra("digital", "playstation");
        Compra c2 = Compra.criarCompra("digital", "xbox");
        Compra c3 = Compra.criarCompra("fisico", "playstation");
        Compra c4 = Compra.criarCompra("fisico", "xbox");

        assertTrue(c1.getDescricao().contains("Playstation"));
        assertTrue(c2.getDescricao().contains("Xbox"));
        assertTrue(c3.getDescricao().contains("Playstation"));
        assertTrue(c4.getDescricao().contains("Xbox"));
    }
}