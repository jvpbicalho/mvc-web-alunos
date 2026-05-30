package com.exemplo.mvc.model;

/**
 * MODEL
 * -----
 * Representa a entidade "Aluno" e concentra a REGRA DE NEGÓCIO.
 * É totalmente independente de HTTP e de HTML: não conhece o Controller
 * nem a View. Pode ser reutilizado em qualquer tipo de aplicação.
 */
public class Aluno {

    private final String nome;
    private final String matricula;

    public Aluno(String nome, String matricula) {
        // Regra de negócio: nome é obrigatório
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório");
        }
        // Regra de negócio: matrícula é obrigatória
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Matrícula obrigatória");
        }
        this.nome = nome.trim();
        this.matricula = matricula.trim();
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }
}
