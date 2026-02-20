package br.com.automacao.suporte;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Stream;
import javax.swing.JOptionPane;

public class LogEngine {
    private final List<br.com.automacao.suporte.Diagnostico> baseConhecimento;

    public LogEngine() {
        this.baseConhecimento = new ArrayList<>();
        carregarRegrasPadrao();
    }

    private void carregarRegrasPadrao() {
        // BANCO DE DADOS
        baseConhecimento.add(new Diagnostico("is not accepting connections", "BANCO OFFLINE", "Serviço do Postgres parou ou disco cheio."));
        baseConhecimento.add(new Diagnostico("FATAL: remaining connection slots", "LIMITE DE CONEXÕES", "Aumente o 'max_connections' no postgresql.conf."));
        baseConhecimento.add(new Diagnostico("could not connect to server: Connection refused", "ERRO DE REDE/FIREWALL", "Verifique o IP e a porta 5432 no Windows."));
        baseConhecimento.add(new Diagnostico("deadlock detected", "CONFLITO DE TRANSAÇÃO", "Dois processos travaram o mesmo registro."));
        baseConhecimento.add(new Diagnostico("duplicate key value violates unique constraint", "CHAVE DUPLICADA", "Registro com código já existente no banco."));

        // --- AUTOMAÇÃO / FISCAL ---
        baseConhecimento.add(new Diagnostico("Communication error with SEFAZ", "ERRO DE NOTA FISCAL", "Falha de comunicação ou certificado digital vencido."));
        baseConhecimento.add(new Diagnostico("The device is not ready", "ERRO DE PERIFÉRICO", "Verifique cabos e portas COM da impressora/balança."));
        baseConhecimento.add(new Diagnostico("Out of memory", "FALHA DE MEMÓRIA JAVA", "Aumente o parâmetro -Xmx no atalho do sistema."));
    }

    public void analisarArquivoUnico(String caminhoArquivo) {
        Path path = Paths.get(caminhoArquivo);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("🔎 ANALISANDO LOG: " + path.getFileName());
        System.out.println("=".repeat(50));

        try (Stream<String> linhas = Files.lines(path, StandardCharsets.ISO_8859_1)) {
            linhas.forEach(linha -> {
                for (var d : baseConhecimento) {
                    if (d.existeNa(linha)) {
                        System.out.println("\n🚨 [" + d.titulo() + "]");
                        System.out.println("👉 Sugestão: " + d.sugestao());
                        System.out.println("📍 Trecho: " + linha.trim());
                    }
                }
            });
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro na leitura: " + e.getMessage());
        }
    }
}