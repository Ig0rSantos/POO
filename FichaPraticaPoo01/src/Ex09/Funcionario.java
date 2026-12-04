package Ex09;

public class Funcionario {

    private String nome;
    private String email;
    private String departamento;
    private double salarioAnual;

    // construtor


    public Funcionario(String nome, String email, String departamento, double salarioAnual) {
        this.nome = nome;
        this.email = email;
        this.departamento = departamento;
        this.salarioAnual = salarioAnual;
    }

    // metodo getters e setters

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double getSalarioAnual() {
        return salarioAnual;
    }


    public void aumentarSalario(double percentagem){
            if (percentagem > 0) {
                this.salarioAnual += this.salarioAnual * (percentagem / 100);
                System.out.println("\nSalario aumentadou em " + percentagem + "%.");
            } else {
                System.out.println("\nPercentagem invalida.");
            }
        }

    public void exibirDetalhes(){
        System.out.println("\n======================================================");
        System.out.println("O funcionario " + this.nome + " do departamento " + this.departamento  +" com o email "+this.email + " tem um salario de: " + this.salarioAnual);

        System.out.println(" AUMENTO DO SALARIO");
        System.out.println("O funcionario " + this.nome + " do departamento " + this.departamento + " com o email "+this.email + " após o aumento o salario é de: " + this.salarioAnual);
        System.out.println("======================================================");
    }
}

