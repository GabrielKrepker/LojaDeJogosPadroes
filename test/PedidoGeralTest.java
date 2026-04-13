import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoGeralTest {

    @Test
    public void pedidoDigitalPlaystation() {

        Pedido pedido = new Pedido("digital", "playstation");

        assertEquals("Jogo Digital - Playstation", pedido.getResumo());
        assertEquals(100.0, pedido.getPreco());
    }

    @Test
    public void pedidoFisicoXbox() {

        Pedido pedido = new Pedido("fisico", "xbox");

        assertEquals("Jogo Físico - Xbox", pedido.getResumo());
        assertEquals(150.0, pedido.getPreco());
    }

    @Test
    public void pedidoDigitalXbox() {

        Pedido pedido = new Pedido("digital", "xbox");

        assertTrue(pedido.getResumo().contains("Digital"));
        assertTrue(pedido.getResumo().contains("Xbox"));
    }

    @Test
    public void pedidoFisicoPlaystation() {

        Pedido pedido = new Pedido("fisico", "playstation");

        assertTrue(pedido.getResumo().contains("Físico"));
        assertTrue(pedido.getResumo().contains("Playstation"));
    }

    @Test
    public void pedidoCompletoComPagamentoERegistro() {

        SistemaCompras.getInstance().getCompras().clear();

        Pedido pedido = new Pedido("digital", "playstation");

        pedido.pagar("pix");
        pedido.finalizar();

        assertTrue(pedido.getPagamento().contains("Pix"));
        assertEquals(1, SistemaCompras.getInstance().getCompras().size());
    }

    @Test
    public void deveTestarVariasCompras() {

        SistemaCompras.getInstance().getCompras().clear();

        Pedido p1 = new Pedido("digital", "playstation");
        Pedido p2 = new Pedido("fisico", "xbox");

        p1.finalizar();
        p2.finalizar();

        assertEquals(2, SistemaCompras.getInstance().getCompras().size());
    }
}