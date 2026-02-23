package org.example.GetConnection.br.com.caelum.jdbc.modelo.JavaBeans;

import java.util.Calendar;

public class Contato {

    //Atributos
    private Long id;
    private String nome;
    private String email;
    private String endereco;
    private Calendar dataNascimento;


    //Getters and Setters

    // NOME
    public String getNome() {
        return this.nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Email
    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Endereco
    public String getEndereco() {
        return this.endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    // Data de Nascimento
    public Calendar getDataNascimento() {
        return this.dataNascimento;
    }

    public void setDataNascimento(Calendar dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    // ID
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
