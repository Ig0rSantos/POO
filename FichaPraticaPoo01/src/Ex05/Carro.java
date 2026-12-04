package Ex05;

public class Carro {

    private String marca;
    private  String modelo;
    private String cor;
    private int anoFabrico;

    // construtor


    public Carro(String marca, String modelo, int anoFabrico) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.anoFabrico = anoFabrico;
    }

    // 3- Metodo de acessos (getters e e setters)


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getAnoFabrico() {
        return anoFabrico;
    }

    public void setAnoFabrico(int anoFabrico) {
        this.anoFabrico = anoFabrico;
    }


    // metodos normais
    public void ligar(){

        System.out.println("O" + this.marca + " " + this.modelo + " " + this.cor + "está ligado");
    }
}
