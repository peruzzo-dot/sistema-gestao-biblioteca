public class Main {
    public static void main(String[] args) {
        // Criando dois livros para a nossa bliblioteca
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis");
        Livro livro2 = new Livro("O Alquimista", "Paulo Coelho");

        System.out.println("--- Testando Emprestimo ---");
        livro1.exibirInformacoes();

        livro1.emprestar();
        
        System.out.println("--- Status Atualizado ---");
        livro1.exibirInformacoes();
        livro2.exibirInformacoes();
}
}
