public class Pedido {

    private Compra compra;
    private String pagamento;

    public Pedido(String tipoJogo, String plataforma) {
        this.compra = Compra.criarCompra(tipoJogo, plataforma);
    }

    public void pagar(String metodo) {

        if (metodo.equalsIgnoreCase("pix")) {
            pagamento = "Pago com Pix: " + compra.getPreco();
        } else {
            pagamento = "Pago com Cartão: " + compra.getPreco();
        }
    }

    public void finalizar() {
        SistemaCompras.getInstance().adicionar(compra.getDescricao());
    }

    public String getResumo() {
        return compra.getDescricao();
    }

    public double getPreco() {
        return compra.getPreco();
    }

    public String getPagamento() {
        return pagamento;
    }
}