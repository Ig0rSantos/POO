package Ex05;

public class Main {

    public static void main(String[] args) {

        Carro carro1=new Carro ("Mercedes", "A250", 2025);
        Carro carro2=new Carro ("Honda", "Jazz", 2025);


        carro1.ligar();
        carro2.ligar();

        //System.out.println("O carro " + carro1.ligar());
        //System.out.println("0 carro " +carro2.ligar());
    }
}
