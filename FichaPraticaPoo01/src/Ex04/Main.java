package Ex04;

public class Main {
    public static void main(String[] args) {


        Circulo circulo1=new Circulo("Verde", 30);
        Circulo circulo2=new Circulo("Amarelo", 10);


        System.out.println("==========PERIMETRO MAIOR==============");


        //TODO: REVER ESTE EXERCICIO

        if (circulo1.calcularPerimetro() > circulo2.calcularPerimetro()) {

            System.out.println("circilo 1");
            System.out.println("Area: " + circulo1.calcularArea());
            System.out.println("Perimetro: " + circulo1.calcularPerimetro());


        }else {
            System.out.println("Circulo 2");
            System.out.println("Area: " + circulo2.calcularArea());
            System.out.println("Perimetro: " + circulo2.calcularPerimetro());

        }

        System.out.println("COR DO CIRCULO 1");
        System.out.println(circulo1.getCor());

    }
}
