package br.main;

import br.tarefa.Tarefa;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Tarefa> tarefas = Arrays.asList(
                new Tarefa("Desenvolver módulo de login", "alta", 10),
                new Tarefa("Criar layout da página inicial", "média", 6),
                new Tarefa("Revisar documentação", "baixa", 4),
                new Tarefa("Implementar API de pagamentos", "alta", 15),
                new Tarefa("Testes automatizados", "alta", 12)
        );

        // 1. Filtrar tarefas com prioridade alta
        List<Tarefa> tarefasAlta = tarefas.stream()
                .filter(t -> t.getPrioridade().equalsIgnoreCase("alta"))
                .collect(Collectors.toList());

        System.out.println("Tarefas de prioridade ALTA:");
        tarefasAlta.forEach(System.out::println);

        // 2. Mapear para exibir apenas descrições
        System.out.println("\nDescrições das tarefas de prioridade ALTA:");
        tarefasAlta.stream()
                .map(Tarefa::getDescricao)
                .forEach(System.out::println);

        // 3. Calcular tempo total das tarefas de prioridade alta
        int tempoTotalAlta = tarefasAlta.stream()
                .mapToInt(Tarefa::getTempoEstimado)
                .sum();

        System.out.println("\nTempo total estimado (tarefas ALTA): " + tempoTotalAlta + " horas");

        // 4. Ordenar as tarefas por prioridade
        System.out.println("\nTodas as tarefas ordenadas por prioridade:");
        tarefas.stream()
                .sorted(Comparator.comparing(Tarefa::getPrioridade))
                .forEach(System.out::println);
    }
}
