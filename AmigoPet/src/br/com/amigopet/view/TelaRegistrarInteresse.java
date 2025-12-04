package br.com.amigopet.view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;

import br.com.amigopet.dao.AnimalDAO;
import br.com.amigopet.dao.InteresseAdocaoDAO;
import br.com.amigopet.model.Animal;
import br.com.amigopet.model.InteresseAdocao;
import br.com.amigopet.model.Pessoa;

public class TelaRegistrarInteresse extends JFrame {

    private static final long serialVersionUID = 1L;

    private Pessoa usuarioLogado;
    private Integer idAnimalSelecionado; // Novo campo para armazenar o ID se vier do construtor

    private JTable tabelaAnimais;
    private DefaultTableModel modelo;
    private JTextArea txtObservacao;
    private JButton btnRegistrar;
    private JButton btnFechar;
    
    // --- CONSTRUTOR ORIGINAL (LISTA TODOS OS ANIMAIS) ---
    public TelaRegistrarInteresse(Pessoa usuarioLogado) {
        this(usuarioLogado, null); // Chama o novo construtor interno passando 'null' para idAnimal
    }

    // --- NOVO CONSTRUTOR PARA CORRIGIR O ERRO DE COMPILAÇÃO ---
    public TelaRegistrarInteresse(Pessoa usuarioLogado, int idAnimal) {
        this(usuarioLogado, Integer.valueOf(idAnimal)); // Chama o construtor interno com o ID
    }

    // --- CONSTRUTOR INTERNO CENTRALIZADO (Pode ser private) ---
    private TelaRegistrarInteresse(Pessoa usuarioLogado, Integer idAnimal) {
        this.usuarioLogado = usuarioLogado;
        this.idAnimalSelecionado = idAnimal; // Armazena o ID se houver
        
        // ... restante da inicialização da tela ...

        setTitle("Registrar Interesse de Adoção - AmigoPet");
        setSize(800, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Selecione um animal e registre seu interesse:");
        // Ajusta a label se um animal já estiver selecionado
        if (idAnimalSelecionado != null) {
            lblTitulo.setText("Registrar interesse para o animal ID: " + idAnimalSelecionado);
        }
        lblTitulo.setBounds(20, 10, 400, 25);
        add(lblTitulo);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nome");
        modelo.addColumn("Espécie");
        modelo.addColumn("Sexo");
        modelo.addColumn("Porte");
        modelo.addColumn("Idade");
        modelo.addColumn("Status");

        tabelaAnimais = new JTable(modelo);
        JScrollPane scrollTabela = new JScrollPane(tabelaAnimais);
        scrollTabela.setBounds(20, 40, 740, 220);
        add(scrollTabela);

        JLabel lblObs = new JLabel("Observação (opcional):");
        lblObs.setBounds(20, 270, 200, 25);
        add(lblObs);

        txtObservacao = new JTextArea();
        JScrollPane scrollObs = new JScrollPane(txtObservacao);
        scrollObs.setBounds(20, 300, 500, 80);
        add(scrollObs);

        btnRegistrar = new JButton("Registrar Interesse");
        btnRegistrar.setBounds(540, 300, 180, 30);
        add(btnRegistrar);

        btnFechar = new JButton("Fechar");
        btnFechar.setBounds(540, 350, 180, 30);
        add(btnFechar);

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarInteresse();
            }
        });

        btnFechar.addActionListener(e -> dispose());

        carregarAnimais();
        
        // Se um animal foi selecionado, desabilita a tabela e pré-seleciona a linha (se encontrado)
        if (idAnimalSelecionado != null) {
            tabelaAnimais.setEnabled(false);
            // Poderia adicionar lógica aqui para buscar o animal e exibir APENAS ele.
            // Por simplicidade, mantemos a lista, mas desabilitamos a seleção.
        }
    }

    private void carregarAnimais() {
        // ... (o corpo deste método não precisa de grandes alterações,
        // mas você pode filtrar a lista se idAnimalSelecionado != null) ...
        try {
            AnimalDAO dao = new AnimalDAO();
            List<Animal> lista;
            
            if (idAnimalSelecionado != null) {
                // Se um ID foi passado, busca apenas esse animal
                Animal animalUnico = dao.buscarPorId(idAnimalSelecionado);
                lista = (animalUnico != null) ? List.of(animalUnico) : List.of();
            } else {
                // Caso contrário, lista todos (comportamento original)
                lista = dao.listarTodos();
            }

            modelo.setRowCount(0);

            for (Animal a : lista) {
                modelo.addRow(new Object[] {
                        a.getId(),
                        a.getNome(),
                        a.getEspecie(),
                        a.getSexo(),
                        a.getPorte(),
                        a.getIdadeAproximada(),
                        a.getStatus()
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Erro ao carregar animais:\n" + e.getMessage(),
                    "Erro de banco",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Erro inesperado ao carregar animais:\n" + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarInteresse() {
        try {
            // 1. Determina o ID do animal a ser registrado
            int idAnimal;
            if (idAnimalSelecionado != null) {
                // Usa o ID vindo do construtor
                idAnimal = idAnimalSelecionado.intValue();
            } else {
                // Se a tela abriu para lista, exige que a linha seja selecionada
                int linha = tabelaAnimais.getSelectedRow();

                if (linha == -1) {
                    JOptionPane.showMessageDialog(this,
                            "Selecione um animal da lista.",
                            "Atenção",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
                idAnimal = Integer.parseInt(tabelaAnimais.getValueAt(linha, 0).toString());
            }

            String observacao = txtObservacao.getText().trim();

            InteresseAdocao interesse = new InteresseAdocao();
            interesse.setIdPessoa(usuarioLogado.getId()); // OK
            interesse.setIdAnimal(idAnimal);
            interesse.setDataInteresse(LocalDate.now().toString());
            interesse.setObservacao(observacao);
            interesse.setStatus("PENDENTE");

            // ... (restante do código de registro sem alterações) ...
            
            InteresseAdocaoDAO dao = new InteresseAdocaoDAO();

            try {
                dao.inserir(interesse);
                JOptionPane.showMessageDialog(this,
                        "Interesse registrado com sucesso!",
                        "Sucesso",
                        JOptionPane.INFORMATION_MESSAGE);
                txtObservacao.setText("");
                
                // Se veio do construtor com ID, fecha a tela após o registro
                if (idAnimalSelecionado != null) {
                    dispose(); 
                }
                
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this,
                        "Erro ao salvar interesse no banco:\n" + e.getMessage(),
                        "Erro de banco",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Erro inesperado ao registrar interesse:\n" + ex.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}