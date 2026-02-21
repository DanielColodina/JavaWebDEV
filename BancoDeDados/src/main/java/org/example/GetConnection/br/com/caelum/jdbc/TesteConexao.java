package org.example.GetConnection.br.com.caelum.jdbc;

import java.sql.Connection;

import java.io.IOException;
import java.sql.SQLException;

public class TesteConexao {
    public static void main(String [] args) throws SQLException, IOException {

        Connection connection = (Connection)
                new ConnectionFactory().getConnection();
        System.out.println("Conexão Estabelecida! ");
        connection.close();
    }

}
