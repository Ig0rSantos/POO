package Ex09;

public class Main {
    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario("Igor", "igor@exemplo.com", "IT", 45000);
        //  Exibir todos os dados do funcionário
        funcionario.exibirDetalhes();

        //  Aumentar o salário (exemplo: 15%)
        funcionario.aumentarSalario(15);

        // Exibir novamente os dados do funcionário
        funcionario.exibirDetalhes();
    }
}




