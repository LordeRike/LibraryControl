public class Livro {
    private String titulo;
    private String autor; 
    private int paginas;
    
    
    public Livro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public void exibirInfo(){
        System.out.println("== Livro ==");
        System.out.println("== Titulo: "+titulo+" ==");
        System.out.println("== Autor: "+autor+" ==");
        System.out.println("== Nº Paginas: "+paginas+" ==");
    }

}