package controller;

import model.Livro;
import model.Emprestimo;

import java.util.ArrayList;

public class BibliotecaController {
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarLivro(String titulo, String autor, String isbn, int edicao) {
        if (isbn == null || isbn.isBlank() || edicao <= 0) {
            System.out.println("Erro: ISBN e edição são obrigatórios!");
            return;
        }
        livros.add(new Livro(titulo, autor, isbn, edicao));
        System.out.println("Livro cadastrado com sucesso!");
    }

    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        System.out.println("Lista de livros:");
        for (int i = 0; i < livros.size(); i++) {
            Livro l = livros.get(i);
            System.out.println(i + " - " + l.getTitulo() + " | Autor: " + l.getAutor() +
                    " | ISBN: " + l.getIsbn() + " | Edição: " + l.getEdicao());
        }
    }

    public void emprestarLivro(int indiceLivro, String usuario, String tipoUsuario) {
        if (indiceLivro < 0 || indiceLivro >= livros.size()) {
            System.out.println("Livro inválido!");
            return;
        }
        Livro livro = livros.get(indiceLivro);

        for (Emprestimo e : emprestimos) {
            if (e.getLivro().equals(livro) && e.getUsuario().equalsIgnoreCase(usuario)) {
                System.out.println("Erro: Usuário já possui este livro emprestado!");
                return;
            }
        }

        Emprestimo emprestimo = new Emprestimo(livro, usuario, tipoUsuario);
        emprestimos.add(emprestimo);

        System.out.println("Livro \"" + livro.getTitulo() + "\" emprestado para " + usuario +
                " (Devolução até " + emprestimo.getDataDevolucao() + ")");
    }

    public void listarEmprestimos() {
        if (emprestimos.isEmpty()) {
            System.out.println("Nenhum empréstimo realizado.");
            return;
        }
        for (Emprestimo e : emprestimos) {
            System.out.println("Aluno: " + e.getUsuario() +
                    " | Livro: " + e.getLivro().getTitulo() +
                    " | Devolução: " + e.getDataDevolucao() +
                    " | Multa: R$" + e.calcularMulta());
        }
    }

    public void relatorioMaisEmprestados() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
            return;
        }
        System.out.println("📊 Relatório - Livros mais emprestados:");
        livros.stream()
                .sorted((l1, l2) -> Integer.compare(l2.getVezesEmprestado(), l1.getVezesEmprestado()))
                .forEach(l -> System.out.println(l.getTitulo() + " - " + l.getVezesEmprestado() + " empréstimos"));
    }

    public void devolverLivro(String usuario, int indiceEmprestimo) {
        if (indiceEmprestimo < 0 || indiceEmprestimo >= emprestimos.size()) {
            System.out.println("Índice inválido!");
            return;
        }

        Emprestimo emprestimo = emprestimos.get(indiceEmprestimo);

        if (!emprestimo.getUsuario().equalsIgnoreCase(usuario)) {
            System.out.println("Erro: Este empréstimo não pertence ao usuário " + usuario);
            return;
        }

        long multa = emprestimo.calcularMulta();
        emprestimos.remove(emprestimo);

        System.out.println("✅ Livro \"" + emprestimo.getLivro().getTitulo() + "\" devolvido por " + usuario);
        if (multa > 0) {
            System.out.println("⚠️ Multa por atraso: R$" + multa);
        } else {
            System.out.println("Devolução realizada sem multas.");
        }
    }

    public void listarEmprestimosPorUsuario(String usuario) {
        boolean encontrou = false;
        System.out.println("📚 Empréstimos ativos de " + usuario + ":");
        for (int i = 0; i < emprestimos.size(); i++) {
            Emprestimo e = emprestimos.get(i);
            if (e.getUsuario().equalsIgnoreCase(usuario)) {
                encontrou = true;
                System.out.println(i + " - Livro: " + e.getLivro().getTitulo() +
                        " | Devolução até: " + e.getDataDevolucao() +
                        " | Multa atual: R$" + e.calcularMulta());
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum empréstimo encontrado para este usuário.");
        }
    }


}
