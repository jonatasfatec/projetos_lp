package br.com.amigopet.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import br.com.amigopet.dao.AgendamentoCastracaoDAO;
import br.com.amigopet.model.AgendamentoCastracao;

import java.sql.SQLException;
import java.util.List;

public class TelaListaAgendamentos extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTable tabela;
    private DefaultTableModel modelo;

    public TelaListaAgendamentos() {

        setTitle("Agendamentos de Castração");
        setSize(750, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Pessoa");
        modelo.addColumn("Animal");
        modelo.addColumn("Data");
        modelo.addColumn("Status");

        tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(20, 20, 700, 300);
        add(scroll);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(320, 335, 100, 25);
        add(btnVoltar);

        btnVoltar.addActionListener(e -> dispose());

        carregarDados();
    }

    private void carregarDados() {
        try {
            AgendamentoCastracaoDAO dao = new AgendamentoCastracaoDAO();
            List<AgendamentoCastracao> lista = dao.listarTodos();

            for (AgendamentoCastracao a : lista) {
                modelo.addRow(new Object[]{
                        a.getId(),
                        a.getIdPessoa(),
                        a.getNomeAnimal(),
                        a.getDataAgendada(),
                        a.getStatus()
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }
}
