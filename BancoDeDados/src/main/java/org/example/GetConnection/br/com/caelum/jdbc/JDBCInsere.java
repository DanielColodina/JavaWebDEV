package org.example.GetConnection.br.com.caelum.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Calendar;
import java.sql.Date;

public class JDBCInsere {

    public static void main(String[] args) throws SQLException {

        Connection con = null;

        try {
            con = new ConnectionFactory().getConnection();

            System.out.println("Gravando 123....");

            //Conectando


            //Cria um preparedStatement
            String sql = "insert into contatos "
                    + "(nome, email, endereco, dataNascimento)"
                    + "values(?,?,?,?)";

            PreparedStatement stmt = con.prepareStatement(sql);


            stmt.setString(1, "Maria do Bairro");
            stmt.setString(2, "contato@gmail.com");
            stmt.setString(3, "rua m24 q26");
            stmt.setDate(4, new java.sql.Date(Calendar.getInstance().getTimeInMillis()));

            //Executa



            System.out.println("Gravado com sucesso!");
        } catch (SQLException e) {
            System.out.println(e);
        } finally {
            con.close();
        }
    }
}
