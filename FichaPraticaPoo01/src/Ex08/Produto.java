package Ex08;

public class Produto {

    private String nome;
    private double preco;
    private int quantidadeStock = 0;

// construtor

    public Produto(String nome, double preco, int quantidadeStock) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeStock = quantidadeStock;
    }


    // getters e setters


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidadeStock() {
        return quantidadeStock;
    }

    public void setQuantidadeStock(int quantidadeStock) {
        this.quantidadeStock = quantidadeStock;
    }


    public void maisStock(){
        this.quantidadeStock++;
        return this.quantidadeStock;
    }
}
