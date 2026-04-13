import java.util.ArrayList;
import java.util.List;

public class SistemaCompras {

    private static SistemaCompras instance = new SistemaCompras();
    private List<String> compras = new ArrayList<>();

    private SistemaCompras() {}

    public static SistemaCompras getInstance() {
        return instance;
    }

    public void adicionar(String compra) {
        compras.add(compra);
    }

    public List<String> getCompras() {
        return compras;
    }
}