package Ex07;

public class Main {
    public static void main(String[] args) {

Aluno aluno1 = new Aluno("Manelito", 20, "aeio@exemplo.com", "Matematica", 15);
Aluno aluno2=new Aluno("John", 18, "aeio@exemplo.com", "Matematica",  7.5);

       aluno1.exibirDetalhes();
       aluno1.mediaCurso();
       aluno2.exibirDetalhes();
       aluno2.mediaCurso();

        System.out.println("===========================");

        aluno1.felizAniversario();
        aluno1.exibirDetalhes();
        aluno2.felizAniversario();
        aluno2.exibirDetalhes();


        System.out.println("===========DECISÃO FINAL===========");
        if(aluno1.mediaCurso()){
            System.out.println(aluno1.getNome() + ": Aprovado");
            System.out.println(aluno2.getNome() + ": Aprovado");
        }else{
            System.out.println(aluno1.getNome() + ": Reprovado");
            System.out.println(aluno2.getNome() + ": Reprovado");
        }
    }
}
