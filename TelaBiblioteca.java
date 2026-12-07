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
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaBiblioteca tela = new TelaBiblioteca();
            tela.setVisible(true);
        });
    }
}
