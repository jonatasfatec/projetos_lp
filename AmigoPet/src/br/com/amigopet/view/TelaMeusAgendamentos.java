package br.com.amigopet.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import br.com.amigopet.dao.AgendamentoCastracaoDAO;
import br.com.amigopet.model.AgendamentoCastracao;
import br.com.amigopet.model.Pessoa;

import java.sql.SQLException;
import java.util.List;

public class TelaMeusAgendamentos extends JFrame {

    private static final long serialVersionUID = 1L;

    public TelaMeusAgendamentos(Pessoa usuario) {

        setTitle("Meus Agendamentos");
        setSize(650, 430);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Animal");
        modelo.addColumn("Data");
        modelo.addColumn("Status");

        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(20, 20, 600, 300);
        add(scroll);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(270, 335, 100, 25);
        add(btnVoltar);

        btnVoltar.addActionListener(e -> dispose());

        try {
            AgendamentoCastracaoDAO dao = new AgendamentoCastracaoDAO();
            List<AgendamentoCastracao> lista = dao.listarPorPessoa(usuario.getId());

            for (AgendamentoCastracao a : lista) {
                modelo.addRow(new Object[]{
                        a.getId(),
                        a.getNomeAnimal(),
                        a.getDataAgendada(),
                        a.getStatus()
                });
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
