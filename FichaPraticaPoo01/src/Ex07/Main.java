package Ex07;

public class Main {
    public static void main(String[] args) {

Aluno aluno1 = new Aluno("Manelito", 20, "aeio@exemplo.com", "Matematica", 15);
Aluno aluno2=new Aluno("John", 18, "aeio@exemplo.com", "Matematica", (int) 7.5);

        System.out.println("A media do " + aluno1.getNome() + " foi de " + aluno1.getMedia() + " valores");
        aluno1.mediaCurso();
        System.out.println("idade do " + aluno1.getNome() + ": " + aluno1.felizAniversario() );

        System.out.println("=============================");

        aluno2.mediaCurso();

        System.out.println("idade do " + aluno2.getNome() + ": " + aluno2.felizAniversario());


    }
}
