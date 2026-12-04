package Ex02;

public class ContaBancaria {

    private String titular;
    private String iban;
    private double saldo=0;
    private int anoDeAbertura=2025;
    private double margemDeEmprestimo=0.5;
    private double valorEmDivida=0;

// construtor

    public ContaBancaria(String titular, String iban, double saldo, int anoDeAbertura, double margemDeEmprestimo, double valorEmDivida) {
        this.titular = titular;
        this.iban = iban;
        this.saldo = saldo;
        this.anoDeAbertura = anoDeAbertura;
        this.margemDeEmprestimo = margemDeEmprestimo;
        this.valorEmDivida = valorEmDivida;
    }

//metodo





    public void pedirEmprestimo(double valorPedir){
        double valorPedir = 0;

        valorPedir=this.saldo*this.margemDeEmprestimo;

        if(this.saldo>= valorPedir){
            System.out.println("valor concedido: " + valorPedir);
        }else{
            System.out.println("Não te posso emprestar");
        }
        if (this.valorEmDivida>this.saldo) {
            System.out.println(" o novo pedido é automáticamente desconsiderado.");

        }

    }
}
