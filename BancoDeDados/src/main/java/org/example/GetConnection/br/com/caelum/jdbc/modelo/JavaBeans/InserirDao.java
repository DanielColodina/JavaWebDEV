package org.example.GetConnection.br.com.caelum.jdbc.modelo.JavaBeans;

import org.example.GetConnection.br.com.caelum.jdbc.modelo.JavaBeans.Contato;
import java.util.Calendar;

public class InserirDao {

    public static void main(String []args) {
        //Contato para gravar

        Contato contato = new Contato();
        contato.setNome("Maria");
        contato.setEndereco("Ruam m25");
        contato.setEmail("Maria22@gmail.com");
        contato.setDataNascimento(Calendar.getInstance());

        //Grave essa conexão
        ContatoDao dao = new ContatoDao();

        //metodo adiciona
        dao.adiciona(contato);

        System.out.println("GRAVADO O CONTATO");

    }

}
