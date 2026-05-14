public class Livro {
    private String titulo;
    private String autor; 
    private int paginas;
    boolean disponivel;
    
    
    public Livro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.disponivel = true;
    }

    public void exibirInfo(){
        System.out.println("== Livro ==");
        System.out.println("== Titulo: "+titulo+" ==");
        System.out.println("== Autor: "+autor+" ==");
        System.out.println("== Nº Paginas: "+paginas+" ==");
    }

    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Livro emprestado");
        } else {
            System.out.println("Livro não disponível");
        }
    }

}