package techStore;

public class PagamentoCartao extends MetodoPagamento {

    public PagamentoCartao() {
        this.taxa = 0.05;
    }

    @Override
    public String getDescricao() {
        return "Cartão de Crédito";
    }

    @Override
    public void processarPagamento(double valor) {
        double total = calcularTotalComTaxa(valor);
        System.out.println("\n# Processando pagamento via " + getDescricao());
        System.out.printf("# Valor original: R$%.2f%n", valor);
        System.out.println("# Taxa aplicada: 5%");
        System.out.printf("# Valor com taxa: R$%.2f%n", total);
        System.out.println("# Pagamento realizado com sucesso!");
    }
}
