package br.com.amigopet.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import br.com.amigopet.dao.AnimalDAO;
import br.com.amigopet.model.Animal;

public class TelaCadastroAnimal extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtNome;
    private JTextField txtEspecie;
    private JComboBox<String> comboSexo;
    private JComboBox<String> comboPorte;
    private JTextField txtIdade;
    private JTextArea txtDescricao;
    private JComboBox<String> comboStatus;

    private JButton btnSalvar;
    private JButton btnCancelar;

    public TelaCadastroAnimal() {
        setTitle("Cadastro de Animal - AmigoPet");
        setSize(480, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(30, 20, 100, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(140, 20, 280, 25);
        add(txtNome);

        JLabel lblEspecie = new JLabel("Espécie:");
        lblEspecie.setBounds(30, 60, 100, 25);
        add(lblEspecie);

        txtEspecie = new JTextField();
        txtEspecie.setBounds(140, 60, 180, 25);
        add(txtEspecie);

        JLabel lblSexo = new JLabel("Sexo:");
        lblSexo.setBounds(30, 100, 100, 25);
        add(lblSexo);

        comboSexo = new JComboBox<>(new String[] { "Macho", "Fêmea" });
        comboSexo.setBounds(140, 100, 120, 25);
        add(comboSexo);

        JLabel lblPorte = new JLabel("Porte:");
        lblPorte.setBounds(30, 140, 100, 25);
        add(lblPorte);

        comboPorte = new JComboBox<>(new String[] { "Pequeno", "Médio", "Grande" });
        comboPorte.setBounds(140, 140, 120, 25);
        add(comboPorte);

        JLabel lblIdade = new JLabel("Idade aproximada:");
        lblIdade.setBounds(30, 180, 120, 25);
        add(lblIdade);

        txtIdade = new JTextField();
        txtIdade.setBounds(160, 180, 60, 25);
        add(txtIdade);

        JLabel lblDescricao = new JLabel("Descrição:");
        lblDescricao.setBounds(30, 220, 100, 25);
        add(lblDescricao);

        txtDescricao = new JTextArea();
        JScrollPane scroll = new JScrollPane(txtDescricao);
        scroll.setBounds(140, 220, 280, 70);
        add(scroll);

        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(30, 300, 100, 25);
        add(lblStatus);

        comboStatus = new JComboBox<>(new String[] { "DISPONIVEL", "ADOTADO" });
        comboStatus.setBounds(140, 300, 140, 25);
        add(comboStatus);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(140, 340, 100, 30);
        add(btnSalvar);

        btnCancelar = new JButton("Fechar");
        btnCancelar.setBounds(260, 340, 100, 30);
        add(btnCancelar);

        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarAnimal();
            }
        });

        btnCancelar.addActionListener(e -> dispose());
    }

    private void salvarAnimal() {
        try {
            String nome = txtNome.getText().trim();
            String especie = txtEspecie.getText().trim();
            String sexo = (String) comboSexo.getSelectedItem();
            String porte = (String) comboPorte.getSelectedItem();
            String idadeStr = txtIdade.getText().trim();
            String descricao = txtDescricao.getText().trim();
            String status = (String) comboStatus.getSelectedItem();

            // Validação de campos obrigatórios
            if (nome.isEmpty() || especie.isEmpty() || sexo == null || porte == null
                    || idadeStr.isEmpty() || status == null) {
                JOptionPane.showMessageDialog(this,
                        "Preencha todos os campos obrigatórios.",
                        "Atenção",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int idade;
            try {
                idade = Integer.parseInt(idadeStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Idade deve ser um número inteiro.",
                        "Erro de validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Animal animal = new Animal();
            animal.setNome(nome);
            animal.setEspecie(especie);
            animal.setSexo(sexo);
            animal.setPorte(porte);
            animal.setIdadeAproximada(idade);
            animal.setDescricao(descricao);
            animal.setStatus(status);

            AnimalDAO dao = new AnimalDAO();

            try {
                dao.inserir(animal); // se o método for void e lançar SQLException
                JOptionPane.showMessageDialog(this,
                        "Animal cadastrado com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                limparCampos();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao salvar no banco:\n" + e.getMessage(),
                        "Erro de banco",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro inesperado: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtEspecie.setText("");
        txtIdade.setText("");
        txtDescricao.setText("");
        comboSexo.setSelectedIndex(0);
        comboPorte.setSelectedIndex(0);
        comboStatus.setSelectedIndex(0);
    }
}
