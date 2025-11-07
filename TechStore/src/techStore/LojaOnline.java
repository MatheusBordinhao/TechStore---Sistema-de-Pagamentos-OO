package techStore;

import java.util.Scanner;

public class LojaOnline {

    public static void realizarPagamento(Pagamento metodo, double valor) {
        metodo.processarPagamento(valor);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem-vindo à TechStore!");
        System.out.print("Digite o valor da compra: ");
        double valor = scanner.nextDouble();

        System.out.println("Escolha o método de pagamento:");
        System.out.println("1 - Cartão de Crédito");
        System.out.println("2 - Boleto Bancário");
        System.out.println("3 - Pix");
        System.out.print("\nOpção escolhida: ");
        int opcao = scanner.nextInt();

        Pagamento metodoPagamento;

        switch (opcao) {
            case 1:
                metodoPagamento = new PagamentoCartao();
                break;
            case 2:
                metodoPagamento = new PagamentoBoleto();
                break;
            case 3:
                metodoPagamento = new PagamentoPix();
                break;
            default:
                System.out.println("Opção inválida.");
                scanner.close();
                return;
        }

        realizarPagamento(metodoPagamento, valor);
        scanner.close();
    }
}
