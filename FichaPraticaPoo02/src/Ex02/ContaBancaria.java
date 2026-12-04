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


    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getAnoDeAbertura() {
        return anoDeAbertura;
    }

    public void setAnoDeAbertura(int anoDeAbertura) {
        this.anoDeAbertura = anoDeAbertura;
    }

    public double getMargemDeEmprestimo() {
        return margemDeEmprestimo;
    }

    public void setMargemDeEmprestimo(double margemDeEmprestimo) {
        this.margemDeEmprestimo = margemDeEmprestimo;
    }

    public double getValorEmDivida() {
        return valorEmDivida;
    }

    public void setValorEmDivida(double valorEmDivida) {
        this.valorEmDivida = valorEmDivida;
    }



    // metodo

    public void pedirEmprestimo(double valorPedir){
        double valorPedido = 0;

        valorPedir=this.saldo*this.margemDeEmprestimo;

        if(this.saldo>= valorPedido){
            System.out.println("valor concedido: " + valorPedido);
            this.saldo-=valorPedido;
        }else{
            System.out.println("Não te posso emprestar");
        }
        if (this.valorEmDivida>this.saldo) {
            System.out.println(" o novo pedido é automáticamente desconsiderado.");

        }

    }
}
