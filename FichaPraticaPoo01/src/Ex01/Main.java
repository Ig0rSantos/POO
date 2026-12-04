package Ex01;

public class Main {

    public static void main(String[] args){

       Pessoa pessoa1=new Pessoa("Igor", 41, 1.82);
       Pessoa pessoa2=new Pessoa("Joana", 40, 1.55);

        System.out.println("PESSOA 1");
        System.out.println(pessoa1.getNome());
        System.out.println(pessoa1.getIdade());
        System.out.println(pessoa1.getAltura());


        System.out.println("PESSOA 2:");
        System.out.println(pessoa2.getNome());
        System.out.println(pessoa2.getIdade());
        System.out.println(pessoa2.getAltura());

    }
}
