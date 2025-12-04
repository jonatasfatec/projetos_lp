package br.com.amigopet.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import br.com.amigopet.dao.AnimalDAO;
import br.com.amigopet.model.Animal;
import br.com.amigopet.model.Pessoa;

import java.sql.SQLException;
import java.util.List;

public class TelaListaAnimaisCidadao extends JFrame {

    private static final long serialVersionUID = 1L;

    private Pessoa usuario;
    private JTable tabela;
    private DefaultTableModel modelo;

    public TelaListaAnimaisCidadao(Pessoa usuario) {
        this.usuario = usuario;

        setTitle("Animais Disponíveis para Adoção");
        setSize(750, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nome");
        modelo.addColumn("Espécie");
        modelo.addColumn("Idade");
        modelo.addColumn("Status");

        tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(20, 20, 700, 280);
        add(scroll);

        JButton btnAdotar = new JButton("Registrar Interesse");
        btnAdotar.setBounds(180, 320, 180, 25);
        add(btnAdotar);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(390, 320, 120, 25);
        add(btnVoltar);

        btnAdotar.addActionListener(e -> abrirInteresse());
        btnVoltar.addActionListener(e -> dispose());

        carregarDados();
    }

    private void abrirInteresse() {
        int row = tabela.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um animal.");
            return;
        }

        int idAnimal = (int) tabela.getValueAt(row, 0);

        TelaRegistrarInteresse tela = new TelaRegistrarInteresse(usuario, idAnimal);
        tela.setVisible(true);
    }

    private void carregarDados() {
        try {
            AnimalDAO dao = new AnimalDAO();
            List<Animal> lista = dao.listarTodos();

            for (Animal a : lista) {
                modelo.addRow(new Object[]{
                        a.getId(),
                        a.getNome(),
                        a.getEspecie(),
                        a.getIdadeAproximada(),
                        a.getStatus()
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }
}
