package techStore;

public interface Pagamento {
    void processarPagamento(double valor);
    String getDescricao();
}
