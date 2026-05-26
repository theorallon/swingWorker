import javax.swing.*;
import java.util.List;

// SwingWorker<ResultadoFinal, AtualizacaoParcial>
public class MeuTrabalhador extends SwingWorker<String, Integer> {

    private final JLabel statusLabel;
    private final JProgressBar progressBar;

    public MeuTrabalhador(JLabel statusLabel, JProgressBar progressBar) {
        this.statusLabel = statusLabel;
        this.progressBar = progressBar;
    }

    @Override
    protected String doInBackground() throws Exception {
        for (int i = 1; i <= 100; i++) {
            Thread.sleep(50); // Simula carga de trabalho
            
            // Envia o progresso para o método process()
            publish(i); 
            
            // Define a propriedade de progresso interna (opcional)
            setProgress(i); 
        }
        return "Tarefa Concluída com Sucesso!";
    }

    @Override
    protected void process(List<Integer> chunks) {
        // Recebe os valores enviados pelo publish()
        // Pegamos o último valor da lista para atualizar a UI
        int ultimoValor = chunks.get(chunks.size() - 1);
        statusLabel.setText("Processando: " + ultimoValor + "%");
        progressBar.setValue(ultimoValor);
    }

    @Override
    protected void done() {
        try {
            // get() recupera o que foi retornado no doInBackground()
            String mensagem = get(); 
            statusLabel.setText(mensagem);
        } catch (Exception e) {
            statusLabel.setText("Erro na tarefa.");
        }
    }
}
