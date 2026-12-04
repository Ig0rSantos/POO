package Ex08;


    public class Produto {

        private String nome;
        private double preco;
        private int quantidadeStock=0;

        public Produto(String nome, double preco) {
            this.nome = nome;
            this.preco = preco;
        }

        public String getNome() {
            return nome;
        }

        public double getPreco() {
            return preco;
        }

        public int getQuantidadeStock() {
            return quantidadeStock;
        }

        public void setPreco(double preco) {
            this.preco = preco;
        }
        int quantidadeComprada=0;
        public void adquirirStock(int entradaDeStock) {
            if (entradaDeStock > 0) {
                this.quantidadeStock += entradaDeStock;
                System.out.println(" Foram adicionadas " + entradaDeStock + " unidades.  O stock atual é de: " + this.quantidadeStock);
            } else {
                System.out.println("Não temos stock suficiente.");
            }
        }

        public void venderProduto(int quantidadeVendida) {
            if (this.quantidadeStock > 0 && this.quantidadeStock >= quantidadeVendida) {
                double total = this.preco * quantidadeVendida;
                this.quantidadeStock -= quantidadeVendida;
                System.out.println("Venda efetuada! O total da venda foi de: " + total + " euros. Stock restante: " + this.quantidadeStock);
            } else {
                System.out.println("Nao e possivel realizar a venda (stock insuficiente ou quantidade invalida).");
            }
        }

        public void exibirDetalhes(){
            System.out.println(this.nome + "|" + this.preco + "|" + this.quantidadeStock);
        }

    }
