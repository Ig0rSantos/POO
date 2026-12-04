package Ex02;

import Ex01.Pessoa;

public class Main {

    public static void main(String[] args){
        Edificio edificio1=new Edificio("MiraGAia", "41", "Gaia", "Cinza", 3,true );


        System.out.println("Edificio MiraGaia");
        System.out.println("Nome do edificio: " + edificio1.getNome());
        System.out.println("Nome da Rua" + edificio1.getRua());
        System.out.println("Nome da cidade: " + edificio1.getCidade());
        System.out.println("Cor atual da fachada: " + edificio1.getCorFachada());
        System.out.println("O edificio tem: " + edificio1.getNumeroAndares() + " andares");
        System.out.println("Tem garagem? " + edificio1.getGaragem());



       edificio1.setCorFachada("verde");
        System.out.println("========================");

        System.out.println("Edificio MiraGaia");
        System.out.println("Nome do edificio: " + edificio1.getNome());
        System.out.println("Nome da Rua" + edificio1.getRua());
        System.out.println("Nome da cidade: " + edificio1.getCidade());
        System.out.println("Cor da nova fachada" + edificio1.getCorFachada());
    }

}
