package Ex06;

public class Livro {

    private String titulo;
    private  String autor;
    private String categoria;
    private int numeroPaginas;
    private String isbn; // é tipo um codigo de barras de um livro

    // construtor

    public Livro(String ISBN, int numeroPaginas, String categoria, String autor, String titulo) {
        this.isbn = ISBN;
        this.numeroPaginas = numeroPaginas;
        this.categoria = categoria;
        this.autor = autor;
        this.titulo = titulo;
    }


    // 3- Metodo de acessos (getters e e setters)

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getISBN() {
        return isbn;
    }

    public void setISBN(String ISBN) {
        this.isbn = ISBN;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void exibirDetalhe (){
        System.out.println("\nPara o livro temos os seguintes detalhes: " );
        System.out.println("\nAutor: " + this.autor);
        System.out.println("Titulo do livro" + this.titulo);
        System.out.println("Categoria do livro: " + this.categoria);
        System.out.println("Numeros de paginas: " + this.numeroPaginas);
        System.out.println("ISBN: " + this.isbn);
    }

    public void exibirDetalhes(){
        System.out.println("\n======================================================");
        System.out.println(this.titulo+" | "+this.autor+" | "+this.categoria);
        System.out.println("Num. Páginas: "+this.numeroPaginas + " | ISBN: "+this.isbn);
        System.out.println("======================================================");
    }
}
