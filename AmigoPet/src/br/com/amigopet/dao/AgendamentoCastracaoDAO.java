package br.com.amigopet.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.amigopet.model.AgendamentoCastracao;

public class AgendamentoCastracaoDAO {

    // -----------------------------------------
    // 1) INSERIR NOVO AGENDAMENTO
    // -----------------------------------------
    public void inserir(AgendamentoCastracao a) throws SQLException {

        String sql = "INSERT INTO agendamento_castracao "
                   + "(id_pessoa, nome_animal, especie, idade, peso, data_agendada, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, a.getIdPessoa());
            stmt.setString(2, a.getNomeAnimal());
            stmt.setString(3, a.getEspecie());
            stmt.setInt(4, a.getIdade());
            stmt.setDouble(5, a.getPeso());
            stmt.setDate(6, Date.valueOf(a.getDataAgendada())); // yyyy-MM-dd
            stmt.setString(7, a.getStatus());

            stmt.executeUpdate();
            System.out.println("Agendamento criado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao criar agendamento: " + e.getMessage());
            throw e;
        }
    }

    // -----------------------------------------
    // 2) LISTAR AGENDAMENTOS POR ID_PESSOA
    // -----------------------------------------
    public List<AgendamentoCastracao> listarPorPessoa(int idPessoa) throws SQLException {

        List<AgendamentoCastracao> lista = new ArrayList<>();

        String sql = "SELECT * FROM agendamento_castracao WHERE id_pessoa = ?";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPessoa);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    AgendamentoCastracao a = new AgendamentoCastracao();
                    a.setId(rs.getInt("id_agendamento"));
                    a.setIdPessoa(rs.getInt("id_pessoa"));
                    a.setNomeAnimal(rs.getString("nome_animal"));
                    a.setEspecie(rs.getString("especie"));
                    a.setIdade(rs.getInt("idade"));
                    a.setPeso(rs.getDouble("peso"));
                    a.setDataAgendada(rs.getDate("data_agendada").toString());
                    a.setStatus(rs.getString("status"));

                    lista.add(a);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar agendamentos: " + e.getMessage());
            throw e;
        }

        return lista;
    }

    // -----------------------------------------
    // 3) LISTAR TODOS (PARA ADMIN E TESTES)
    // -----------------------------------------
    public List<AgendamentoCastracao> listarTodos() throws SQLException {

        List<AgendamentoCastracao> lista = new ArrayList<>();

        String sql = "SELECT * FROM agendamento_castracao";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                AgendamentoCastracao a = new AgendamentoCastracao();
                a.setId(rs.getInt("id_agendamento"));
                a.setIdPessoa(rs.getInt("id_pessoa"));
                a.setNomeAnimal(rs.getString("nome_animal"));
                a.setEspecie(rs.getString("especie"));
                a.setIdade(rs.getInt("idade"));
                a.setPeso(rs.getDouble("peso"));
                a.setDataAgendada(rs.getDate("data_agendada").toString());
                a.setStatus(rs.getString("status"));

                lista.add(a);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar agendamentos: " + e.getMessage());
            throw e;
        }

        return lista;
    }

    // -----------------------------------------
    // 4) ATUALIZAR STATUS DO AGENDAMENTO
    // -----------------------------------------
    public void atualizarStatus(int idAgendamento, String novoStatus) throws SQLException {

        String sql = "UPDATE agendamento_castracao SET status = ? WHERE id_agendamento = ?";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoStatus);
            stmt.setInt(2, idAgendamento);

            stmt.executeUpdate();
            System.out.println("Status atualizado para: " + novoStatus);

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar status: " + e.getMessage());
            throw e;
        }
    }
}
