package org.example.GetConnection.br.com.caelum.jdbc.modelo.JavaBeans;

import java.util.List;

public class TestarLista {

    public static void main(String []args) {

        ContatoDao dao = new ContatoDao();
        List<Contato> contatos = dao.getLista();

        for (Contato contato : contatos) {
            System.out.println("NOME: "+ contato.getNome());
            System.out.println("EMAIL: "+ contato.getEmail());
            System.out.println("ENDERECO: "+ contato.getEndereco());
            System.out.println("Data Nascimento: "+
                    contato.getDataNascimento().getTime() + "\n");
        }



    }


}
