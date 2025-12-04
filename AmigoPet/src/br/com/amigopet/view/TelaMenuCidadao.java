package br.com.amigopet.view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

import br.com.amigopet.model.Pessoa;

public class TelaMenuCidadao extends JFrame {

    private static final long serialVersionUID = 1L;

    private Pessoa usuario;

    public TelaMenuCidadao(Pessoa usuario) {
        this.usuario = usuario;

        setTitle("AmigoPet - Menu Cidadão");
        setSize(420, 330);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblBemVindo = new JLabel("Olá, " + usuario.getNome());
        lblBemVindo.setBounds(20, 20, 300, 25);
        add(lblBemVindo);

        JButton btnVerAnimais = new JButton("Ver animais para adoção");
        btnVerAnimais.setBounds(100, 60, 230, 25);
        add(btnVerAnimais);

        JButton btnAgendar = new JButton("Agendar castração");
        btnAgendar.setBounds(100, 95, 230, 25);
        add(btnAgendar);

        JButton btnMeusAgendamentos = new JButton("Meus agendamentos");
        btnMeusAgendamentos.setBounds(100, 130, 230, 25);
        add(btnMeusAgendamentos);

        JButton btnMeusInteresses = new JButton("Meus interesses de adoção");
        btnMeusInteresses.setBounds(100, 165, 230, 25);
        add(btnMeusInteresses);

        // VER ANIMAIS
        btnVerAnimais.addActionListener(e -> {
            TelaListaAnimaisCidadao tela = new TelaListaAnimaisCidadao(usuario);
            tela.setVisible(true);
        });

        // AGENDAR CASTRAÇÃO
        btnAgendar.addActionListener(e -> {
            TelaAgendarCastracao tela = new TelaAgendarCastracao(usuario);
            tela.setVisible(true);
        });

        // MEUS AGENDAMENTOS
        btnMeusAgendamentos.addActionListener(e -> {
            TelaMeusAgendamentos tela = new TelaMeusAgendamentos(usuario);
            tela.setVisible(true);
        });

        // MEUS INTERESSES
        btnMeusInteresses.addActionListener(e -> {
            TelaMeusInteresses tela = new TelaMeusInteresses(usuario);
            tela.setVisible(true);
        });
    }
}
