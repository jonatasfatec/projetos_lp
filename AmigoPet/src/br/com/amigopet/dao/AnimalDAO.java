package br.com.amigopet.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.amigopet.model.Animal;

public class AnimalDAO {

    // Inserir novo animal
    public void inserir(Animal a) throws SQLException {

        String sql = "INSERT INTO animal (nome, especie, sexo, porte, idade_aproximada, descricao, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, a.getNome());
            stmt.setString(2, a.getEspecie());
            stmt.setString(3, a.getSexo());
            stmt.setString(4, a.getPorte());
            stmt.setInt(5, a.getIdadeAproximada());
            stmt.setString(6, a.getDescricao());
            stmt.setString(7, a.getStatus());

            stmt.executeUpdate();
            System.out.println("Animal cadastrado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar animal: " + e.getMessage());
            throw e;
        }
    }

    // Listar todos os animais
    public List<Animal> listarTodos() throws SQLException {

        List<Animal> lista = new ArrayList<>();

        String sql = "SELECT * FROM animal";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Animal a = new Animal();
                a.setId(rs.getInt("id_animal"));
                a.setNome(rs.getString("nome"));
                a.setEspecie(rs.getString("especie"));
                a.setSexo(rs.getString("sexo"));
                a.setPorte(rs.getString("porte"));
                a.setIdadeAproximada(rs.getInt("idade_aproximada"));
                a.setDescricao(rs.getString("descricao"));
                a.setStatus(rs.getString("status"));

                lista.add(a);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar animais: " + e.getMessage());
            throw e;
        }

        return lista;
    }

    // Buscar animal por ID
    public Animal buscarPorId(int id) throws SQLException {

        String sql = "SELECT * FROM animal WHERE id_animal = ?";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Animal a = new Animal();
                a.setId(rs.getInt("id_animal"));
                a.setNome(rs.getString("nome"));
                a.setEspecie(rs.getString("especie"));
                a.setSexo(rs.getString("sexo"));
                a.setPorte(rs.getString("porte"));
                a.setIdadeAproximada(rs.getInt("idade_aproximada"));
                a.setDescricao(rs.getString("descricao"));
                a.setStatus(rs.getString("status"));

                return a;
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar animal: " + e.getMessage());
            throw e;
        }

        return null;
    }
}
