package br.com.amigopet.view;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import br.com.amigopet.dao.PessoaDAO;
import br.com.amigopet.model.Pessoa;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class TelaCadastroPessoa extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtNome;
    private JTextField txtCPF;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    private JTextField txtEndereco;
    private JTextField txtSenha;
    private JComboBox<String> cbTipo;

    public TelaCadastroPessoa() {

        setTitle("Cadastro de Usuário - AmigoPet");
        setSize(400, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(30, 20, 100, 25);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(150, 20, 200, 25);
        add(txtNome);

        JLabel lblCPF = new JLabel("CPF:");
        lblCPF.setBounds(30, 60, 100, 25);
        add(lblCPF);

        txtCPF = new JTextField();
        txtCPF.setBounds(150, 60, 200, 25);
        add(txtCPF);

        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setBounds(30, 100, 100, 25);
        add(lblTelefone);

        txtTelefone = new JTextField();
        txtTelefone.setBounds(150, 100, 200, 25);
        add(txtTelefone);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(30, 140, 100, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(150, 140, 200, 25);
        add(txtEmail);

        JLabel lblEndereco = new JLabel("Endereço:");
        lblEndereco.setBounds(30, 180, 100, 25);
        add(lblEndereco);

        txtEndereco = new JTextField();
        txtEndereco.setBounds(150, 180, 200, 25);
        add(txtEndereco);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(30, 220, 100, 25);
        add(lblSenha);

        txtSenha = new JTextField();
        txtSenha.setBounds(150, 220, 200, 25);
        add(txtSenha);

        JLabel lblTipo = new JLabel("Tipo Usuário:");
        lblTipo.setBounds(30, 260, 100, 25);
        add(lblTipo);

        cbTipo = new JComboBox<>(new String[] {"CIDADAO", "ADMIN"});
        cbTipo.setBounds(150, 260, 200, 25);
        add(cbTipo);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(150, 310, 100, 30);
        add(btnSalvar);

        // Ação do botão Salvar
        btnSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarUsuario();
            }
        });
    }

    private void salvarUsuario() {
        try {
            Pessoa p = new Pessoa();
            p.setNome(txtNome.getText());
            p.setCpf(txtCPF.getText());
            p.setTelefone(txtTelefone.getText());
            p.setEmail(txtEmail.getText());
            p.setEndereco(txtEndereco.getText());
            p.setSenha(txtSenha.getText());
            p.setTipoUsuario(cbTipo.getSelectedItem().toString());

            PessoaDAO dao = new PessoaDAO();
            dao.inserir(p);

            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
            dispose();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + e.getMessage());
        }
    }
}
