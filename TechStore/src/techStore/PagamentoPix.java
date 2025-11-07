package techStore;

public class PagamentoPix extends MetodoPagamento {

    public PagamentoPix() {
        this.taxa = 0.0;
    }

    @Override
    public String getDescricao() {
        return "Pix";
    }

    @Override
    public void processarPagamento(double valor) {
        double total = calcularTotalComTaxa(valor);
        System.out.println("\n# Processando pagamento via " + getDescricao());
        System.out.printf("# Valor original: R$%.2f%n", valor);
        System.out.println("# Taxa aplicada: 0%");
        System.out.printf("# Valor com taxa: R$%.2f%n", total);
        System.out.println("# Pagamento realizado com sucesso!");
    }
}
