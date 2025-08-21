package br.com.testeiniflex;

import java.time.LocalDate;
import java.util.Objects;

public class Pessoa {
    private final String nome;
    private final LocalDate dataNascimento;

    public Pessoa(String nome, LocalDate dataNascimento) {
        this.nome = Objects.requireNonNull(nome, "Nome é obrigatório!");
        this.dataNascimento = Objects.requireNonNull(dataNascimento, "Data de nascimento é obrigatória!");
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}
