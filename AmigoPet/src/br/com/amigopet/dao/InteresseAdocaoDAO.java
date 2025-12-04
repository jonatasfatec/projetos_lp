package br.com.amigopet.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.amigopet.model.InteresseAdocao;

public class InteresseAdocaoDAO {

    // ------------------------------------------------------
    // 1) INSERIR NOVO INTERESSE DE ADOÇÃO
    // ------------------------------------------------------
    public void inserir(InteresseAdocao i) throws SQLException {

        // Ajuste o nome da tabela/colunas se estiver diferente no seu banco
        String sql = "INSERT INTO interesse_adocao "
                   + "(id_pessoa, id_animal, data_interesse, observacao, status) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, i.getIdPessoa());
            stmt.setInt(2, i.getIdAnimal());
            stmt.setDate(3, Date.valueOf(i.getDataInteresse())); // yyyy-MM-dd
            stmt.setString(4, i.getObservacao());
            stmt.setString(5, i.getStatus());

            stmt.executeUpdate();
            System.out.println("Interesse de adoção registrado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao registrar interesse: " + e.getMessage());
            throw e;
        }
    }

    // ------------------------------------------------------
    // 2) LISTAR INTERESSES POR PESSOA (USADO EM "MEUS INTERESSES")
    // ------------------------------------------------------
    public List<InteresseAdocao> listarPorPessoa(int idPessoa) throws SQLException {

        List<InteresseAdocao> lista = new ArrayList<>();

        String sql = "SELECT * FROM interesse_adocao WHERE id_pessoa = ?";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPessoa);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    InteresseAdocao i = new InteresseAdocao();
                    i.setId(rs.getInt("id_interesse"));               // ajuste se o nome da coluna for outro
                    i.setIdPessoa(rs.getInt("id_pessoa"));
                    i.setIdAnimal(rs.getInt("id_animal"));
                    i.setDataInteresse(rs.getDate("data_interesse").toString());
                    i.setObservacao(rs.getString("observacao"));
                    i.setStatus(rs.getString("status"));

                    lista.add(i);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar interesses por pessoa: " + e.getMessage());
            throw e;
        }

        return lista;
    }

    // ------------------------------------------------------
    // 3) LISTAR TODOS OS INTERESSES (USADO PELO ADMIN / TELAListaInteresses)
    // ------------------------------------------------------
    public List<InteresseAdocao> listarTodos() throws SQLException {

        List<InteresseAdocao> lista = new ArrayList<>();

        String sql = "SELECT * FROM interesse_adocao";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                InteresseAdocao i = new InteresseAdocao();
                i.setId(rs.getInt("id_interesse"));               // ajuste se necessário
                i.setIdPessoa(rs.getInt("id_pessoa"));
                i.setIdAnimal(rs.getInt("id_animal"));
                i.setDataInteresse(rs.getDate("data_interesse").toString());
                i.setObservacao(rs.getString("observacao"));
                i.setStatus(rs.getString("status"));

                lista.add(i);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar todos os interesses: " + e.getMessage());
            throw e;
        }

        return lista;
    }
}
