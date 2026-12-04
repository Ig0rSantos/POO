package Ex06;

public class Main {

    public static void main(String[] args) {

Livro livro1= new Livro("2323-4343-0945", 670, "Drama", "Manelito", "Que Susto");
Livro livro2= new Livro("3838-3838-0938", 100, "História", "Sampaio", "História 3");

        livro1.exibirDetalhe();
        System.out.println("\n========================");
        livro2.exibirDetalhe();

        System.out.println("=============================");
        livro1.exibirDetalhes();
        livro2.exibirDetalhes();
        }
}
