package br.edu.ifsp.academia.ui;

import br.edu.ifsp.academia.dao.AlunoDAO;
import br.edu.ifsp.academia.model.Aluno;
import com.google.gson.GsonBuilder;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;

/*
Dupla: João Victor Lima Venceslau - Rayssa Silva de Oliveira

Crie uma tela para cadastro de aluno de academia com os seguintes requisitos,
os seguintes campos são obrigatórios:
1. Nome (String)
2. Idade (int)
3. Peso (float)
4. Altura (float)
5. Objetivo (String)
A tela deve conter os seguintes botões:
1. Incluir (registra no banco de dados, sem consistência)
2. Limpar
3. Apresenta Dados
4. Sair
**/

/** Tela de cadastro de aluno da academia. */
public class TelaCadastroAluno extends JFrame {
    private static final long serialVersionUID = 1L;
    private final JTextField campoNome = new JTextField(25);
    private final JTextField campoIdade = new JTextField(25);
    private final JTextField campoPeso = new JTextField(25);
    private final JTextField campoAltura = new JTextField(25);
    private final JTextField campoObjetivo = new JTextField(25);
    private final AlunoDAO alunoDAO;

    public TelaCadastroAluno() throws SQLException {
        super("Cadastro de Aluno - Academia");
        alunoDAO = new AlunoDAO();
        configurarJanela();
        montarTela();
    }

    private void configurarJanela() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(520, 390);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void montarTela() {
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        painelPrincipal.setBackground(new Color(245, 247, 250));

        JLabel titulo = new JLabel("Cadastro de aluno da academia", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setForeground(new Color(30, 65, 110));
        painelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel painelCampos = new JPanel(new GridBagLayout());
        painelCampos.setOpaque(false);
        adicionarCampo(painelCampos, "Nome:", campoNome, 0);
        adicionarCampo(painelCampos, "Idade:", campoIdade, 1);
        adicionarCampo(painelCampos, "Peso (kg):", campoPeso, 2);
        adicionarCampo(painelCampos, "Altura (m):", campoAltura, 3);
        adicionarCampo(painelCampos, "Objetivo:", campoObjetivo, 4);
        painelPrincipal.add(painelCampos, BorderLayout.CENTER);

        JButton botaoIncluir = new JButton("Incluir");
        JButton botaoLimpar = new JButton("Limpar");
        JButton botaoApresentar = new JButton("Apresenta Dados");
        JButton botaoSair = new JButton("Sair");

        botaoIncluir.addActionListener(event -> incluirAluno());
        botaoLimpar.addActionListener(event -> limparCampos());
        botaoApresentar.addActionListener(event -> apresentarDados());
        botaoSair.addActionListener(event -> sair());

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        painelBotoes.setOpaque(false);
        painelBotoes.add(botaoIncluir);
        painelBotoes.add(botaoLimpar);
        painelBotoes.add(botaoApresentar);
        painelBotoes.add(botaoSair);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        setContentPane(painelPrincipal);
        getRootPane().setDefaultButton(botaoIncluir);
    }

    private void adicionarCampo(JPanel painel, String rotulo, JTextField campo, int linha) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = linha;
        labelConstraints.anchor = GridBagConstraints.LINE_END;
        labelConstraints.insets = new Insets(6, 4, 6, 10);
        painel.add(new JLabel(rotulo), labelConstraints);

        GridBagConstraints fieldConstraints = new GridBagConstraints();
        fieldConstraints.gridx = 1;
        fieldConstraints.gridy = linha;
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.insets = new Insets(6, 4, 6, 4);
        painel.add(campo, fieldConstraints);
    }

    private Aluno lerAlunoDaTela() {
        String nome = campoNome.getText().trim();
        String idadeTexto = campoIdade.getText().trim();
        String pesoTexto = campoPeso.getText().trim().replace(',', '.');
        String alturaTexto = campoAltura.getText().trim().replace(',', '.');
        String objetivo = campoObjetivo.getText().trim();

        if (nome.isEmpty() || idadeTexto.isEmpty() || pesoTexto.isEmpty()
                || alturaTexto.isEmpty() || objetivo.isEmpty()) {
            throw new IllegalArgumentException("Preencha todos os campos obrigatórios.");
        }

        try {
            int idade = Integer.parseInt(idadeTexto);
            float peso = Float.parseFloat(pesoTexto);
            float altura = Float.parseFloat(alturaTexto);
            return new Aluno(nome, idade, peso, altura, objetivo);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Idade deve ser inteira; peso e altura devem ser números.");
        }
    }

    private void incluirAluno() {
        try {
            Aluno aluno = lerAlunoDaTela();
            alunoDAO.inserir(aluno);
            JOptionPane.showMessageDialog(this, "Aluno incluído com sucesso!", "Sucesso",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao gravar no banco de dados:\n" + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void apresentarDados() {
        try {
            Aluno aluno = lerAlunoDaTela();
            String json = new GsonBuilder().setPrettyPrinting().create().toJson(aluno);
            JOptionPane.showMessageDialog(this, json, "Dados do aluno em JSON",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limparCampos() {
        campoNome.setText("");
        campoIdade.setText("");
        campoPeso.setText("");
        campoAltura.setText("");
        campoObjetivo.setText("");
        campoNome.requestFocusInWindow();
    }

    private void sair() {
        dispose();
        System.exit(0);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            try {
                new TelaCadastroAluno().setVisible(true);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null,
                        "Não foi possível iniciar o banco de dados:\n" + e.getMessage(),
                        "Erro de inicialização", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
