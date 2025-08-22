package model;

import java.time.LocalDate;

public class Emprestimo {
    private Livro livro;
    private String usuario;
    private String tipoUsuario; // "aluno" ou "professor"
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, String usuario, String tipoUsuario) {
        this.livro = livro;
        this.usuario = usuario;
        this.tipoUsuario = tipoUsuario.toLowerCase();
        this.dataEmprestimo = LocalDate.now();

        if (tipoUsuario.equalsIgnoreCase("professor")) {
            this.dataDevolucao = dataEmprestimo.plusDays(15);
        } else {
            this.dataDevolucao = dataEmprestimo.plusDays(7);
        }

        livro.registrarEmprestimo();
    }

    public Livro getLivro() { return livro; }
    public String getUsuario() { return usuario; }
    public String getTipoUsuario() { return tipoUsuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }

    public long calcularMulta() {
        LocalDate hoje = LocalDate.now();
        if (hoje.isAfter(dataDevolucao)) {
            long diasAtraso = java.time.temporal.ChronoUnit.DAYS.between(dataDevolucao, hoje);
            return diasAtraso * 2;
        }
        return 0;
    }
}
