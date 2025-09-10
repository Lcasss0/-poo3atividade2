package br.main;

import br.item.Item;
import br.pedido.Pedido;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Criando lista de pedidos
        List<Pedido> pedidos = Arrays.asList(
                new Pedido("João", Arrays.asList(
                        new Item("Notebook", 3000),
                        new Item("Mouse", 100)
                ), true),
                new Pedido("Maria", Arrays.asList(
                        new Item("Celular", 2000),
                        new Item("Fone", 200)
                ), false),
                new Pedido("Carlos", Arrays.asList(
                        new Item("Geladeira", 1800),
                        new Item("Fogão", 1200)
                ), true)
        );

        // 1. Filtrar apenas pedidos pagos
        List<Pedido> pedidosPagos = pedidos.stream()
                .filter(Pedido::isPago)
                .collect(Collectors.toList());

        System.out.println("Pedidos pagos:");
        pedidosPagos.forEach(System.out::println);

        // 2. Calcular total de cada pedido
        System.out.println("\nTotais de cada pedido:");
        pedidosPagos.forEach(p ->
                System.out.println(p.getCliente() + " - Total: R$ " + p.calcularTotal())
        );

        // 3. Aplicar desconto de 10% em pedidos acima de R$ 1000
        Map<String, Double> pedidosComDesconto = pedidosPagos.stream()
                .collect(Collectors.toMap(
                        Pedido::getCliente,
                        p -> {
                            double total = p.calcularTotal();
                            if (total > 1000) {
                                total *= 0.9; // desconto de 10%
                            }
                            return total;
                        }
                ));

        System.out.println("\nPedidos com desconto aplicado (quando necessário):");
        pedidosComDesconto.forEach((cliente, total) ->
                System.out.println(cliente + " - Total com desconto: R$ " + total)
        );

        // 4. Retornar clientes com pedidos > R$ 1500 após desconto
        List<String> clientesAcima1500 = pedidosComDesconto.entrySet().stream()
                .filter(entry -> entry.getValue() > 1500)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println("\nClientes com pedidos superiores a R$ 1500 após desconto:");
        clientesAcima1500.forEach(System.out::println);
    }
}
