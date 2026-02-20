package br.com.automacao.suporte;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;

public class App {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        br.com.automacao.suporte.LogEngine engine = new LogEngine();

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Selecionar Log para Diagnóstico");
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        chooser.setFileFilter(new FileNameExtensionFilter("Arquivos de Log (*.log, *.txt)", "log", "txt"));

        int retorno = chooser.showOpenDialog(null);

        if (retorno == JFileChooser.APPROVE_OPTION) {
            File arquivo = chooser.getSelectedFile();
            engine.analisarArquivoUnico(arquivo.getAbsolutePath());

            JOptionPane.showMessageDialog(null, "Análise concluída!\nConfira os alertas no console do IntelliJ.");
        } else {
            System.exit(0);
        }
    }
}