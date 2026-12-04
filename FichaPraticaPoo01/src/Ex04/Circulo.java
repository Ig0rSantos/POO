package Ex04;

public class Circulo {

    private String cor;
    private double raio;



    // 2- construtor
    public Circulo(String cor, double raio) {

        this.cor = cor; // aceder a variavel de instancia
        this.raio = raio;

    }

     // 3- Metodo de acessos (getters e e setters)

        public String getCor() {
            return cor;
        }

        public void setCor(String corNova) {
            this.cor = corNova;
        } // set NÂO retorna nada



        public double getRaio() {
            return raio;
        }

        public void setRaio(int raio) {
            this.raio = raio;
        }

    // 4- Metodos "normais"

    public double calcularArea() {
        double area = 3.14*(this.raio*this.raio);
        return area;
    }

    public double calcularPerimetro(){
        return 2*3.14* this.raio;
    }


}



