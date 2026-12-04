package Ex08;

public class Main {

    public static void main(String[] args) {

        Produto produto1=new Produto("Massa", 12.99 );
        Produto produto2=new Produto("Arroz", 2.49);
        Produto produto3=new Produto("Feijão", 6.99);

        produto1.exibirDetalhes();
        produto2.exibirDetalhes();
        produto3.exibirDetalhes();

        System.out.println("============================");


        System.out.println("para o produto 1 ");
        produto1.adquirirStock(10);
        System.out.println("============================");
        System.out.println("para o produto 2 ");
        produto2.adquirirStock(100);
        System.out.println("============================");
        System.out.println("para o produto 3 ");
        produto3.adquirirStock(33);
        System.out.println("============================");
        System.out.println("compra inválida:");

        //  Adquirir stock para cada um deles
        produto1.adquirirStock(12);
        produto2.adquirirStock(20);
        produto3.adquirirStock(5);

        //  Tentar fazer uma compra válida
        produto1.venderProduto(2);

        //  Tentar fazer uma compra inválida (excede o stock disponível)
        produto3.venderProduto(10);

        // e) Trocar o preço de um produto
        produto2.setPreco(4.0);

        // f) Tentar fazer uma compra válida (após alteração de preço)
        produto2.venderProduto(3);

        // g) Imprimir o stock dos três produtos
        System.out.println("--- Stock final ---");
        System.out.println(produto1.getNome() + ": " + produto1.getQuantidadeStock());
        System.out.println(produto2.getNome() + ": " + produto2.getQuantidadeStock());
        System.out.println(produto3.getNome() + ": " + produto3.getQuantidadeStock());

    }
}
