package techStore;

public class PagamentoBoleto extends MetodoPagamento {

    public PagamentoBoleto() {
        this.taxa = 0.02;
    }

    @Override
    public String getDescricao() {
        return "Boleto Bancário";
    }

    @Override
    public void processarPagamento(double valor) {
        double total = calcularTotalComTaxa(valor);
        System.out.println("\n# Processando pagamento via " + getDescricao());
        System.out.printf("# Valor original: R$%.2f%n", valor);
        System.out.println("# Taxa aplicada: 2%");
        System.out.printf("# Valor com taxa: R$%.2f%n", total);
        System.out.println("# Pagamento realizado com sucesso!");
    }
}
