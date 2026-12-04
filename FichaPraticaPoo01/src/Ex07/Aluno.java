package Ex07;

public class Aluno {

    private String nome;
    private int idade;
    private  String email;
    private String curso;
    private double media;


    // construtor


    public Aluno(String nome, int idade, String email, String curso, double media) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.curso = curso;
        this.media = media;
    }

    //metodos  getter e setter


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(int media) {
        this.media = media;
    }



    // metodos normais
    public void atributos(){

        System.out.println("ATRIBUTOS");
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.email);
        System.out.println(this.curso);
        System.out.println(this.media);
    }

    public boolean mediaCurso() {
        if (this.media >= 9.5) {
            return true;
        } else {
            return false;
        }
    }

    public void felizAniversario() {
        this.idade++;
    }

    public void exibirDetalhes(){
        System.out.println("\n====================================================================");
        System.out.println("O aluno " + this.nome+" com "+this.idade+" anos e o email "+this.email);
        System.out.println(" no curso de  "+this.curso + " obteve uma media de : "+this.media );
        System.out.println("=======================================================================");
    }


}
