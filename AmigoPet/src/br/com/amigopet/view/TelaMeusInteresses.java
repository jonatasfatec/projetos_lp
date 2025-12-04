package br.com.amigopet.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import br.com.amigopet.dao.InteresseAdocaoDAO;
import br.com.amigopet.model.InteresseAdocao;
import br.com.amigopet.model.Pessoa;

import java.sql.SQLException;
import java.util.List;

public class TelaMeusInteresses extends JFrame {

    private static final long serialVersionUID = 1L;

    public TelaMeusInteresses(Pessoa usuario) {

        setTitle("Meus Interesses de Adoção");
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
            InteresseAdocaoDAO dao = new InteresseAdocaoDAO();
            List<InteresseAdocao> lista = dao.listarPorPessoa(usuario.getId());

            for (InteresseAdocao i : lista) {
                modelo.addRow(new Object[]{
                        i.getId(),
                        i.getIdAnimal(),
                        i.getDataInteresse(),
                        i.getStatus()
                });
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
