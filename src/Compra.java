public class Compra {

    private IJogo jogo;
    private IPlataforma plataforma;

    private Compra() {}

    public static Compra criarCompra(String tipoJogo, String tipoPlataforma) {

        Compra compra = new Compra();

        if (tipoJogo.equalsIgnoreCase("digital")) {
            compra.jogo = new JogoDigital();
        } else if (tipoJogo.equalsIgnoreCase("fisico")) {
            compra.jogo = new JogoFisico();
        }

        if (tipoPlataforma.equalsIgnoreCase("playstation")) {
            compra.plataforma = new Playstation();
        } else {
            compra.plataforma = new Xbox();
        }

        return compra;
    }

    public String getDescricao() {
        return jogo.getDescricao() + " - " + plataforma.getNome();
    }

    public double getPreco() {
        return jogo.getPreco();
    }
}