package br.com.seuusuario.banco.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Cliente {
    private String nome;
    private String cpf;
    private final List<Conta> contas = new ArrayList<>();


    public Cliente(String nome, String cpf) {
        setNome(nome);
        setCpf(cpf);
    }


    public String getNome() { return nome; }
    public String getCpf() { return cpf; }


    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido");
        this.nome = nome;
    }


    public void setCpf(String cpf) {
        if (cpf == null || cpf.isBlank()) throw new IllegalArgumentException("CPF inválido");
        this.cpf = cpf;
    }


    public void adicionarConta(Conta conta) {
        if (conta == null) throw new IllegalArgumentException("Conta não pode ser nula");
        contas.add(conta);
    }


    public List<Conta> getContas() {
        return Collections.unmodifiableList(contas);
    }
}