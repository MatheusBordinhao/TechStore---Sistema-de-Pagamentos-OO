package techStore;

public abstract class MetodoPagamento implements Pagamento {
    protected double taxa;

    public double calcularTotalComTaxa(double valor) {
        return valor + (valor * taxa);
    }

    public abstract String getDescricao();
}

