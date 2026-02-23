/*package org.example.GetConnection.br.com.caelum.jdbc;

import com.mysql.cj.jdbc.ConnectionImpl;
import org.example.GetConnection.br.com.caelum.jdbc.modelo.Contato;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ContatoDAO {

    private Connection connection;

    public ContatoDAO() {
        this.connection = new ConnectionFactory().getConnection();
    }

    //Metodo
    public void adiciona (Contato contato){

        String sql = "INSERT INTO contatos " +
                "(nome, email,endereco,dataNascimento" +
                "values(?,?,?,?)";
        try {
            ConnectionImpl con;
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, contato.getNome());
            stmt.setString(2,contato.getEmail());
            stmt.setString(3,contato.getEndereco);
            stmt.setString(4, new Date(
                    contato.getDataNascimento().getTimeInMIllis()));

            stmt.execute();
            stmt.close();

        } catch (SQLException e) {
            throw new RuntimeException (e);
        }

    }

}
*/