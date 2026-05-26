import java.awt.*;
import java.util.List;
import javax.swing.*;

public class AulaSwingWorker extends JFrame {

    private JButton btnIniciar;
    private JProgressBar progressBar;
    private JTextArea txtLog;

    public AulaSwingWorker() {
        // Configurações básicas da Janela
        setTitle("Dominando SwingWorker");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Componentes de Interface
        btnIniciar = new JButton("Iniciar Processamento Pesado");
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        txtLog = new JTextArea();
        txtLog.setEditable(false);

        // Ação do Botão
        btnIniciar.addActionListener(e -> executarTarefa());

        // Adicionando ao Layout
        add(btnIniciar, BorderLayout.NORTH);
        add(new JScrollPane(txtLog), BorderLayout.CENTER);
        add(progressBar, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
    }

    private void executarTarefa() {
        // Criamos uma instância anônima do SwingWorker
        // <String (Retorno final), Integer (Progresso parcial)>
        SwingWorker<String, Integer> worker = new SwingWorker<String, Integer>() {

            @Override
            protected String doInBackground() throws Exception {
                // ESTA PARTE RODA FORA DA EDT (Em Background)
                publish(0); // Inicia com 0%
                
                for (int i = 1; i <= 10; i++) {
                    Thread.sleep(500); // Simula uma tarefa de 500ms (ex: carregar arquivo)
                    
                    int progresso = i * 10;
                    publish(progresso); // Envia para o método process()
                }

                return "Sucesso: 10 arquivos processados!";
            }

            @Override
            protected void process(List<Integer> chunks) {
                // ESTA PARTE RODA NA EDT (Seguro para atualizar a UI)
                // Pegamos o valor mais recente da lista de atualizações
                int valorAtual = chunks.get(chunks.size() - 1);
                progressBar.setValue(valorAtual);
                txtLog.append("Progresso: " + valorAtual + "%\n");
            }

            @Override
            protected void done() {
                // ESTA PARTE RODA NA EDT (Finalização)
                try {
                    String resultado = get(); // Pega o retorno do doInBackground
                    JOptionPane.showMessageDialog(null, resultado);
                    btnIniciar.setEnabled(true);
                } catch (Exception ex) {
                    txtLog.append("Erro: " + ex.getMessage());
                }
            }
        };

        // Bloqueia o botão para evitar múltiplos cliques na mesma tarefa
        btnIniciar.setEnabled(false);
        txtLog.setText("Iniciando tarefa...\n");
        
        // Dispara o trabalhador
        worker.execute();
    }

    public static void main(String[] args) {
        // Sempre inicie sua interface dentro da EventQueue por segurança
        SwingUtilities.invokeLater(() -> {
            new AulaSwingWorker().setVisible(true);
        });
    }
}