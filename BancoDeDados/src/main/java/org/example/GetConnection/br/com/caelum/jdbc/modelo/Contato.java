package org.example.GetConnection.br.com.caelum.jdbc.modelo;

import java.util.Calendar;

public class Contato {

    //Atributos
    private Long id;
    private String nome;
    private String email;
    private String endereco;
    private String dataNascimento;

    //Metodos getters e setters

    // NOME
    public String getNome(){
        return this.getNome();
    }
    public void setNome(String novo) {
        this.nome = novo;
    }

    // Email
    public String getEmail() {
        return this.getEmail();
    }
    public void setEmail(String novo) {
        this.email = novo;
    }

    //Endereco
    public String getEndereco() {
        return this.getEndereco();
    }
    public void setEndereco(String novo) {
        this.endereco = novo;
    }

    //DataNascimento
    public String getDataNascimento() {
        return this.getDataNascimento();
    }
    public void setDataNascimento(Calendar DataNascimento){
        this.dataNascimento = dataNascimento;
    }

    //ID
    public Long getId(){
        return this.getId();
    }
    public void setId(Long novo) {
        this.id = novo;
    }

    String sql = "Insert Contatos "
}
