package br.com.amigopet.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import br.com.amigopet.dao.InteresseAdocaoDAO;
import br.com.amigopet.model.InteresseAdocao;

import java.sql.SQLException;
import java.util.List;

public class TelaListaInteresses extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTable tabela;
    private DefaultTableModel modelo;

    public TelaListaInteresses() {

        setTitle("Interesses de Adoção");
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
            InteresseAdocaoDAO dao = new InteresseAdocaoDAO();
            // aqui você pode ter um listarTodos(); usei listarPorPessoa(1) só como exemplo antigo
            List<InteresseAdocao> lista = dao.listarTodos();

            for (InteresseAdocao i : lista) {
                modelo.addRow(new Object[]{
                        i.getId(),
                        i.getIdPessoa(),
                        i.getIdAnimal(),
                        i.getDataInteresse(),
                        i.getStatus()
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }
}
