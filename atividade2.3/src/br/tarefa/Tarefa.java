package br.tarefa;

public class Tarefa {
    private String descricao;
    private String prioridade; // baixa, média, alta
    private int tempoEstimado; // em horas

    public Tarefa(String descricao, String prioridade, int tempoEstimado) {
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.tempoEstimado = tempoEstimado;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public int getTempoEstimado() {
        return tempoEstimado;
    }

    @Override
    public String toString() {
        return descricao + " | Prioridade: " + prioridade + " | Tempo: " + tempoEstimado + "h";
    }
}
