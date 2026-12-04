package Ex10;

public class ContaBancaria {

    private String titular;
    private String iban;
    private double saldo=0;

    // construtor

    public ContaBancaria(String nome, String iban) {
        this.titular = nome;
        this.iban = iban;
    }

    // metodos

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

    public void depositar( double valor){
        System.out.println(" foram depositados " + valor + "€ na conta de " + this.titular);
        this.saldo+=valor;
    }
    public void levantar( double valor) {
        if (saldo >= valor) {
            System.out.println("foram levantados " + valor + "€ na conta de " + this.titular);
            this.saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente " + valor + "€ na conta de " + this.titular);
        }
    }

        public void transferencia( ContaBancaria contaDestino, double valor){

            if (this.saldo >= valor) {  // this neste caso representa a conta1
                System.out.println("foram transferidos " + valor + "€ na conta de " + this.titular + " para " + contaDestino.titular);
                this.saldo -= valor;  //this neste caso representa a conta1
                contaDestino.saldo+=valor; // contaDestino é a conta que será enviado o valor
            } else {
                System.out.println(" Saldo insuficiente para transferiri " + valor + "€ na conta de " + this.titular);
            }

        }

        public void exibirDetalhes(){
            System.out.println(this.iban + "|" + this.titular + "|" + this.saldo);
        }
}






