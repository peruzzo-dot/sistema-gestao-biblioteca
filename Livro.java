public class Livro {
    private String titulo;
    private String autor;
    private boolean disponivel;

    // 1. Construtor
    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    // 2. Método de Mostrar Informações
    public void exibirInformacoes() {
        String status = disponivel ? "Disponivel" : "Emprestado";
        System.out.println("Titulo: " + titulo + " | Autor: " + autor + " | Status: " + status);
    }

    // 3. Método de Emprestar
    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Sucesso: O livro " + titulo + " foi emprestado.");
        } else {
            System.out.println("Erro: O livro " + titulo + " ja esta emprestado.");
        }
    }
}