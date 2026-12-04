package Ex03;

public class Retangulo {

    // 1-  variaveis de instancia(atributos)
    private String cor;
    private int largura;
    private int altura;


    // 2- construtor
    public Retangulo(String cor, int largura, int altura) {

        this.cor = cor;
        this.largura = largura;
        this.altura = altura;
    }


    // 3- Metodo de acessos (getters e e setters)
    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getLargura() {
        return largura;
    }

    public void setLargura(int largura) {
        this.largura = largura;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    // 4- Metodos "normais"

    public int calcularArea() {
        int area = this.largura * this.altura;
        return area;
    }

    public int calcularPerimetro(){
        int perimetro= 2*(this.largura + this.altura);
                return perimetro;
    }

}
