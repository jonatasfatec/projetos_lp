package br.com.amigopet.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.com.amigopet.model.Pessoa;

public class PessoaDAO {

    // Método para inserir uma nova pessoa no banco
    public void inserir(Pessoa p) throws SQLException {

        String sql = "INSERT INTO pessoa (nome, cpf, telefone, email, endereco, senha, tipo_usuario) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCpf());
            stmt.setString(3, p.getTelefone());
            stmt.setString(4, p.getEmail());
            stmt.setString(5, p.getEndereco());
            stmt.setString(6, p.getSenha());
            stmt.setString(7, p.getTipoUsuario());

            stmt.executeUpdate();

            System.out.println("Pessoa cadastrada com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao inserir pessoa: " + e.getMessage());
            throw e;
        }
    }

    // Método para buscar um usuário pelo login (email + senha)
    public Pessoa login(String email, String senha) throws SQLException {

        String sql = "SELECT * FROM pessoa WHERE email = ? AND senha = ?";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Pessoa p = new Pessoa();
                p.setId(rs.getInt("id_pessoa"));
                p.setNome(rs.getString("nome"));
                p.setCpf(rs.getString("cpf"));
                p.setTelefone(rs.getString("telefone"));
                p.setEmail(rs.getString("email"));
                p.setEndereco(rs.getString("endereco"));
                p.setSenha(rs.getString("senha"));
                p.setTipoUsuario(rs.getString("tipo_usuario"));

                return p;
            }

        } catch (SQLException e) {
            System.err.println("Erro ao fazer login: " + e.getMessage());
            throw e;
        }

        return null; // não encontrou
    }
}
