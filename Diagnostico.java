package br.com.automacao.suporte;

public record Diagnostico(String padrao, String titulo, String sugestao) {
    public boolean existeNa(String linha) {
        if (linha == null) return false;
        return linha.toLowerCase().contains(padrao.toLowerCase());
    }
}