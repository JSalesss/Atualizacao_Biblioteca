package view;

import controller.BibliotecaController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BibliotecaController controller = new BibliotecaController();
        Scanner sc = new Scanner(System.in);

        controller.cadastrarLivro("Dom Quixote", "Miguel de Cervantes", "123456789", 1);
        controller.cadastrarLivro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", "987654321", 2);

        int opcao;
        do {
            System.out.println("\n📚 MENU BIBLIOTECA");
            System.out.println("1 - Listar Livros");
            System.out.println("2 - Cadastrar Livro");
            System.out.println("3 - Emprestar Livro");
            System.out.println("4 - Listar Empréstimos");
            System.out.println("5 - Relatório de Mais Emprestados");
            System.out.println("6 - Devolver Livro");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> controller.listarLivros();
                case 2 -> {
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Edição: ");
                    int edicao = sc.nextInt();
                    sc.nextLine();
                    controller.cadastrarLivro(titulo, autor, isbn, edicao);
                }
                case 3 -> {
                    controller.listarLivros();
                    System.out.print("Escolha o índice do livro: ");
                    int indice = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Usuário: ");
                    String usuario = sc.nextLine();
                    System.out.print("Tipo (aluno/professor): ");
                    String tipo = sc.nextLine();
                    controller.emprestarLivro(indice, usuario, tipo);
                }
                case 4 -> controller.listarEmprestimos();
                case 5 -> controller.relatorioMaisEmprestados();
                case 6 -> {
                    System.out.print("Usuário: ");
                    String usuario = sc.nextLine();
                    controller.listarEmprestimosPorUsuario(usuario);

                    System.out.print("Digite o índice do empréstimo para devolver: ");
                    int indiceEmprestimo = sc.nextInt();
                    sc.nextLine();
                    controller.devolverLivro(usuario, indiceEmprestimo);
                }
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
