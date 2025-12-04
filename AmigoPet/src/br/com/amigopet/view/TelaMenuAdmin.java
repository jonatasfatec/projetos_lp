package br.com.amigopet.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import br.com.amigopet.model.Pessoa;

public class TelaMenuAdmin extends JFrame {

    private static final long serialVersionUID = 1L;

    private Pessoa usuario;

    public TelaMenuAdmin(Pessoa usuario) {
        this.usuario = usuario;

        setTitle("AmigoPet - Menu Admin");
        setSize(420, 330);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblBemVindo = new JLabel("Admin: " + usuario.getNome());
        lblBemVindo.setBounds(20, 20, 300, 25);
        add(lblBemVindo);

        JButton btnCadastrarAnimal = new JButton("Cadastrar animal");
        btnCadastrarAnimal.setBounds(110, 60, 200, 25);
        add(btnCadastrarAnimal);

        JButton btnListaAnimais = new JButton("Lista de animais");
        btnListaAnimais.setBounds(110, 95, 200, 25);
        add(btnListaAnimais);

        JButton btnVerInteresses = new JButton("Ver interesses de adoção");
        btnVerInteresses.setBounds(110, 130, 200, 25);
        add(btnVerInteresses);

        JButton btnVerAgendamentos = new JButton("Ver agendamentos");
        btnVerAgendamentos.setBounds(110, 165, 200, 25);
        add(btnVerAgendamentos);

        // ABRIR tela de cadastro de animal
        btnCadastrarAnimal.addActionListener(e -> {
            TelaCadastroAnimal tela = new TelaCadastroAnimal();
            tela.setVisible(true);
        });

        // ABRIR lista de animais
        btnListaAnimais.addActionListener(e -> {
            TelaListaAnimaisCidadao tela = new TelaListaAnimaisCidadao(usuario);
            tela.setVisible(true);
        });

        // ABRIR lista de interesses
        btnVerInteresses.addActionListener(e -> {
            TelaListaInteresses tela = new TelaListaInteresses();
            tela.setVisible(true);
        });

        // ABRIR lista de agendamentos
        btnVerAgendamentos.addActionListener(e -> {
            TelaListaAgendamentos tela = new TelaListaAgendamentos();
            tela.setVisible(true);
        });
    }
}
