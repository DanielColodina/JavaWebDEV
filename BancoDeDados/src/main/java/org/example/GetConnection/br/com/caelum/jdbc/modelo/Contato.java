package org.example.GetConnection.br.com.caelum.jdbc.modelo;
import java.util.Calendar;


public class Contato {

    //Conector

    //Atributos
    private Long id;
    private String nome;
    private String email;
    private String endereco;
    private Calendar dataNascimento;

    //Metodos getters e setters

    // NOME
    public String getNome(){
        return this.nome;
    }
    public void setNome(String novo) {
        this.nome = novo;
    }

    // Email
    public String getEmail() {
        return this.email;
    }
    public void setEmail(String novo) {
        this.email = novo;
    }

    //Endereco
    public String getEndereco() {
        return this.endereco;
    }
    public void setEndereco(String novo) {
        this.endereco = novo;
    }

    //DataNascimento
    public Calendar getDataNascimento() {
        return this.dataNascimento;
    }
    public void setDataNascimento(Calendar dataNascimento){
        this.dataNascimento = dataNascimento;
    }

    //ID
    public Long getId(){
        return this.id;
    }
    public void setId(Long novo) {
        this.id = novo;
    }

}
