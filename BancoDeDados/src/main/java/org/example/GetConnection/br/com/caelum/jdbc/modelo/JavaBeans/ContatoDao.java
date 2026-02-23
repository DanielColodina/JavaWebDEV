package org.example.GetConnection.br.com.caelum.jdbc.modelo.JavaBeans;

import org.example.GetConnection.br.com.caelum.jdbc.ConnectionFactory;

//Importações da lista
import java.sql.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;


//Pacotes SQL


public class ContatoDao {

    //Conexao com o banco de dados
    private Connection connection;

    //Construtor da conexão
    public ContatoDao () {
        this.connection = new ConnectionFactory().getConnection();
    }

    public void adiciona(Contato contato) {
        String sql = "INSERT INTO contatos" +
                "(nome, endereco, email, dataNascimento)" +
                "VALUES(?,?,?,?)";
        try {
            //prepared statemenet para inserção
            PreparedStatement stmt = connection.prepareStatement(sql);

            //seta os valores
            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getEndereco());
            stmt.setString(3, contato.getEmail());
            stmt.setDate(4, new Date(
                    contato.getDataNascimento().getTimeInMillis()));

        //Executa
            stmt.execute();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    //Metodo de Lista
    public List<Contato> getLista() {

        try{
            List<Contato> contatos = new ArrayList<Contato>();
            PreparedStatement stmt = this.connection.
                    prepareStatement("SELECT * FROM contatos");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                //Criando o objeto contato
                Contato contato = new Contato();
                contato.setId(rs.getLong("id"));
                contato.setNome(rs.getString("nome"));
                contato.setEmail(rs.getString("email"));
                contato.setEndereco(rs.getString("endereco"));

                //Montando a data atraves do calendar
                Calendar data = Calendar.getInstance();
                data.setTime(rs.getDate("dataNascimento"));
                contato.setDataNascimento(data);

                //Adicionando o objeto a lista
                contatos.add(contato);
            }
            rs.close();
            stmt.close();
            return contatos;
        } catch (SQLException e) {
            throw new RuntimeException (e);
        }
    }

    // Alteração de valores ja exsitentes
    public void altera(Contato contato) {

        String sql = "UPDATE contatos SET NOME=?, email?, endereco=?,"+
                "dataNascimento=? where id=?";

        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1,contato.getNome());
            stmt.setString(2,contato.getEmail());
            stmt.setString(3, contato.getEndereco());
            stmt.setDate(4, new Date(contato.getDataNascimento()
                    .getTimeInMillis()));
            stmt.setLong(5, contato.getId());
            stmt.execute();
            stmt.close();

        }catch(SQLException e) {
           throw new RuntimeException(e);
        }

    }

    //Remoção
    public void remove(Contato contato) {

        try{
            PreparedStatement stmt = connection.prepareStatement("delete" +
                    "from contatos where id=?");

            stmt.setLong(1, contato.getId());

            //Execução
            stmt.execute();
            stmt.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
