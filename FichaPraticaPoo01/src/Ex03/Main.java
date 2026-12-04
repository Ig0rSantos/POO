package Ex03;

public class Main {

    public static void main(String[] args){

        Retangulo retangulo1 = new Retangulo ("Azul", 10,5);
        Retangulo terreno1= new Retangulo("Verde",16, 30);


        System.out.println("Cor:" +
                "" + retangulo1.getCor());
        System.out.println("Altura: " + retangulo1.getAltura());
        System.out.println("Largura" + retangulo1.getLargura());

        System.out.println(retangulo1.calcularArea());
        System.out.println(retangulo1.calcularPerimetro());

        System.out.println("=======================");

        System.out.println("TERRENO");
        System.out.println("Area: " + terreno1.calcularArea());
        System.out.println("Perimetro" + terreno1.calcularPerimetro());
    }
}
