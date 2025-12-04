package br.com.amigopet.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import br.com.amigopet.dao.AgendamentoCastracaoDAO;
import br.com.amigopet.model.AgendamentoCastracao;
import br.com.amigopet.model.Pessoa;

public class TelaAgendarCastracao extends JFrame {

    private static final long serialVersionUID = 1L;

    private Pessoa usuarioLogado;

    private JTextField txtNomeAnimal;
    private JTextField txtEspecie;
    private JTextField txtIdade;
    private JTextField txtPeso;
    private JTextField txtData;
    private JButton btnAgendar;
    private JButton btnFechar;

    public TelaAgendarCastracao(Pessoa usuarioLogado) {
        this.usuarioLogado = usuarioLogado;

        setTitle("Agendar Castração - AmigoPet");
        setSize(380, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblNome = new JLabel("Nome do animal:");
        lblNome.setBounds(20, 20, 120, 25);
        add(lblNome);

        txtNomeAnimal = new JTextField();
        txtNomeAnimal.setBounds(150, 20, 200, 25);
        add(txtNomeAnimal);

        JLabel lblEspecie = new JLabel("Espécie:");
        lblEspecie.setBounds(20, 60, 120, 25);
        add(lblEspecie);

        txtEspecie = new JTextField();
        txtEspecie.setBounds(150, 60, 200, 25);
        add(txtEspecie);

        JLabel lblIdade = new JLabel("Idade (anos):");
        lblIdade.setBounds(20, 100, 120, 25);
        add(lblIdade);

        txtIdade = new JTextField();
        txtIdade.setBounds(150, 100, 80, 25);
        add(txtIdade);

        JLabel lblPeso = new JLabel("Peso (kg):");
        lblPeso.setBounds(20, 140, 120, 25);
        add(lblPeso);

        txtPeso = new JTextField();
        txtPeso.setBounds(150, 140, 80, 25);
        add(txtPeso);

        JLabel lblData = new JLabel("Data (AAAA-MM-DD):");
        lblData.setBounds(20, 180, 150, 25);
        add(lblData);

        txtData = new JTextField();
        txtData.setBounds(170, 180, 120, 25);
        add(txtData);

        btnAgendar = new JButton("Agendar");
        btnAgendar.setBounds(80, 230, 100, 30);
        add(btnAgendar);

        btnFechar = new JButton("Fechar");
        btnFechar.setBounds(200, 230, 100, 30);
        add(btnFechar);

        btnAgendar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agendar();
            }
        });

        btnFechar.addActionListener(e -> dispose());
    }

    private void agendar() {
        try {
            String nomeAnimal = txtNomeAnimal.getText().trim();
            String especie = txtEspecie.getText().trim();
            String idadeStr = txtIdade.getText().trim();
            String pesoStr = txtPeso.getText().trim();
            String data = txtData.getText().trim();

            // Validação de campos
            if (nomeAnimal.isEmpty() || especie.isEmpty() || idadeStr.isEmpty()
                    || pesoStr.isEmpty() || data.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Preencha todos os campos.",
                        "Atenção",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int idade;
            double peso;

            try {
                idade = Integer.parseInt(idadeStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Idade deve ser um número inteiro.",
                        "Erro de validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                peso = Double.parseDouble(pesoStr.replace(",", "."));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Peso deve ser um número (ex: 10.5).",
                        "Erro de validação",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            AgendamentoCastracao ag = new AgendamentoCastracao();
            ag.setIdPessoa(usuarioLogado.getId()); // ajuste se for getIdPessoa()
            ag.setNomeAnimal(nomeAnimal);
            ag.setEspecie(especie);
            ag.setIdade(idade);
            ag.setPeso(peso);
            ag.setDataAgendada(data);
            ag.setStatus("PENDENTE");

            AgendamentoCastracaoDAO dao = new AgendamentoCastracaoDAO();

            try {
                dao.inserir(ag);
                JOptionPane.showMessageDialog(this,
                        "Agendamento realizado com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                limparCampos();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao salvar agendamento no banco:\n" + e.getMessage(),
                        "Erro de banco",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro inesperado ao agendar:\n" + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void limparCampos() {
        txtNomeAnimal.setText("");
        txtEspecie.setText("");
        txtIdade.setText("");
        txtPeso.setText("");
        txtData.setText("");
    }
}
