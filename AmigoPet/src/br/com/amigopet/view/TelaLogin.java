package br.com.amigopet.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import br.com.amigopet.dao.PessoaDAO;
import br.com.amigopet.model.Pessoa;

public class TelaLogin extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtEmail;
    private JPasswordField txtSenha;
    private JButton btnEntrar;

    public TelaLogin() {
        setTitle("AmigoPet - Login");
        setSize(400, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblEmail = new JLabel("E-mail:");
        lblEmail.setBounds(40, 30, 80, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(120, 30, 220, 25);
        add(txtEmail);

        JLabel lblSenha = new JLabel("Senha:");
        lblSenha.setBounds(40, 70, 80, 25);
        add(lblSenha);

        txtSenha = new JPasswordField();
        txtSenha.setBounds(120, 70, 220, 25);
        add(txtSenha);

        btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(150, 120, 100, 30);
        add(btnEntrar);

        btnEntrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                realizarLogin();
            }
        });
    }

    private void realizarLogin() {
        try {
            String email = txtEmail.getText().trim();
            String senha = new String(txtSenha.getPassword()).trim();

            // Validação de campos
            if (email.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Preencha e-mail e senha.",
                        "Campos obrigatórios",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            PessoaDAO dao = new PessoaDAO();
            Pessoa usuario = null;

            // Tratamento de exceções de banco
            try {
                usuario = dao.login(email, senha);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao conectar ao banco:\n" + e.getMessage(),
                        "Erro de Banco",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validar retorno do DAO
            if (usuario == null) {
                JOptionPane.showMessageDialog(this,
                        "Usuário ou senha inválidos.",
                        "Acesso negado",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Redirecionar para menus
            if ("ADMIN".equalsIgnoreCase(usuario.getTipoUsuario())) {
                TelaMenuAdmin menuAdmin = new TelaMenuAdmin(usuario);
                menuAdmin.setVisible(true);
            } else {
                TelaMenuCidadao menuCidadao = new TelaMenuCidadao(usuario);
                menuCidadao.setVisible(true);
            }

            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro inesperado: " + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    // opcional: para testar só a tela
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new TelaLogin().setVisible(true);
        });
    }
}
