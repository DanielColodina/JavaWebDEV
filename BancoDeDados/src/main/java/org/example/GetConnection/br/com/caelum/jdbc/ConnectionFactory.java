package org.example.GetConnection.br.com.caelum.jdbc;
import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;


public class ConnectionFactory {

        public Connection getConnection() throws SQLException {
            try {
                return (Connection)
                        DriverManager.getConnection("jdbc:mysql://localhost:3306/eventosapp",
                        "root",
                        "admin" );
            } catch (SQLException e) {
                throw new SQLException(e);
            }
        }
}
