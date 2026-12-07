import javax.swing.*;
import java.awt.*;

public class TelaBiblioteca extends JFrame {

    private JTextField campoTitulo;
    private JTextField campoAutor;
    private JLabel textoSituacao;

    private JButton botaoCadastrar;
    private JButton botaoConsultar;
    private JButton botaoEmprestar;
    private JButton botaoDevolver;

    private Livro livro;

    public TelaBiblioteca() {
        setTitle("Sistema de Biblioteca");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JPanel painelCampos = new JPanel(new GridLayout(2, 2, 5, 10));

        JLabel labelTitulo = new JLabel("Título:");
        campoTitulo = new JTextField();

        JLabel labelAutor = new JLabel("Autor:");
        campoAutor = new JTextField();

        painelCampos.add(labelTitulo);
        painelCampos.add(campoTitulo);
        painelCampos.add(labelAutor);
        painelCampos.add(campoAutor);

        JPanel painelBotoes = new JPanel(new GridLayout(2, 2, 10, 10));

        botaoCadastrar = new JButton("Cadastrar");
        botaoConsultar = new JButton("Consultar");
        botaoEmprestar = new JButton("Emprestar");
        botaoDevolver = new JButton("Devolver");

        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoConsultar);
        painelBotoes.add(botaoEmprestar);
        painelBotoes.add(botaoDevolver);

        textoSituacao = new JLabel("Situação: Nenhum livro cadastrado.");

        add(painelCampos, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);
        add(textoSituacao, BorderLayout.SOUTH);

        ((JPanel) getContentPane()).setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        botaoCadastrar.addActionListener(e -> cadastrar());
        botaoConsultar.addActionListener(e -> consultar());
        botaoEmprestar.addActionListener(e -> emprestar());
        botaoDevolver.addActionListener(e -> devolver());
    }

    private boolean temLivro() {
        if (livro == null) {
            JOptionPane.showMessageDialog(this, "Cadastre um livro primeiro");
            return false;
        }
        return true;
    }

    private void cadastrar() {
        try {
            livro = new Livro(campoTitulo.getText(), campoAutor.getText());
            textoSituacao.setText("Situação: " + livro.getSituacao());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void consultar() {
        if (temLivro()) {
            JOptionPane.showMessageDialog(this, "Título: " + livro.getTitulo() + "\nAutor: " + livro.getAutor() + "\nSituação: " + livro.getSituacao());
        }
    }

    private void emprestar() {
        try {
            if (temLivro()) {
                livro.emprestar();
                textoSituacao.setText("Situação: " + livro.getSituacao());
            }
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void devolver() {
        try {
            if (temLivro()) {
                livro.devolver();
                textoSituacao.setText("Situação: " + livro.getSituacao());
            }
        } catch (IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaBiblioteca tela = new TelaBiblioteca();
            tela.setVisible(true);
        });
    }
}
