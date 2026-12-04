package Ex01;

public class Main {
    public static void main(String[] args) {

        // Instanciação dos quatro objetos Carro com os respetivos atributos via construtor
        Carro carroFiat = new Carro("Fiat", "500", "Rosa", 2016, 90, 1000, TipoCombustivel.GASOLINA, 8);
        Carro carroFerrari = new Carro("Ferrari", "SF90", "Vermelho", 2022, 800, 5000, TipoCombustivel.GASOLINA, 23);
        Carro carroPeugeot = new Carro("Peugeot", "108", "Cinza", 1965, 200, 900, TipoCombustivel.DIESEL, 15);
        Carro carroMataVelhos = new Carro("Mata", "Velhos", "Amarelo", 1970, 1200, 1500, TipoCombustivel.GPL, 20);

        // Liga todos os carros antes de iniciar as corridas
        carroFiat.ligar();
        carroFerrari.ligar();
        carroPeugeot.ligar();
        carroMataVelhos.ligar();

        System.out.println("======================================================");

        // Corrida 1: compara carroFiat e carroFerrari, guarda o vencedor e mostra os detalhes
        System.out.println("VENCEDOR CORRIDA 1");
        Carro vencedor1 = carroFiat.corrida(carroFerrari);
        vencedor1.exibirDetalhes();

        System.out.println("\n======================================================");

        // Corrida 2: compara carroPeugeot e carroMataVelhos, guarda o vencedor e mostra os detalhes
        System.out.println("VENCEDOR CORRIDA 2");
        Carro vencedor2 = carroPeugeot.corrida(carroMataVelhos);
        vencedor2.exibirDetalhes();

        System.out.println("\n======================================================");

        // Corrida final: coloca frente a frente os vencedores das duas corridas anteriores
        System.out.println("VENCEDOR CORRIDA FINAL");
        Carro vencedorFinal = vencedor1.corrida(vencedor2);
        vencedorFinal.exibirDetalhes();
    }
}