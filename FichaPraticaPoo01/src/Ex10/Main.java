package Ex10;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("Joaquim", "PT50 123 456 234");
        ContaBancaria conta2 = new ContaBancaria("Joana", "PT50 123 345 789");
        ContaBancaria conta3 = new ContaBancaria("João", "PT50 789 383 987");

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();

        System.out.println("========================================================");

        conta1.depositar(500);
        conta2.depositar(25);

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();

        System.out.println("========================================================");

        conta1.levantar(100);
        conta2.levantar(2500);

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();

        System.out.println("========================================================");

        conta1.transferencia(conta3, 50);
        conta2.transferencia(conta1, 3.5);

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();
    }
}
