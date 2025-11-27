package app;

import domain.Cliente;
import observers.NotificacaoEmailObserver;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        List<Cliente> clientes = new ArrayList<>();
        Cliente clienteAtual = null;
        boolean executando = true;

        while (executando) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Adicionar Novo Cliente");
            System.out.println("2. Selecionar Cliente Existente");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            String menuPrincipal = scanner.nextLine();

            switch (menuPrincipal) {
                case "1":
                    System.out.print("Digite o nome do Cliente: ");
                    String nome = scanner.nextLine();
                    Cliente novoCliente = new Cliente(nome);
                    novoCliente.adicionarObserver(new NotificacaoEmailObserver());
                    clientes.add(novoCliente);
                    clienteAtual = novoCliente;
                    System.out.println("Cliente adicionado e selecionado!");
                    break;
                case "2":
                    if (clientes.isEmpty()) {
                        System.out.println("Nenhum cliente cadastrado!");
                        break;
                    }
                    System.out.println("Clientes cadastrados:");
                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println((i+1) + ". " + clientes.get(i).getNome());
                    }
                    System.out.print("Selecione o número do cliente: ");
                    try {
                        int idx = Integer.parseInt(scanner.nextLine()) - 1;
                        if (idx >= 0 && idx < clientes.size()) {
                            clienteAtual = clientes.get(idx);
                            System.out.println("Cliente selecionado: " + clienteAtual.getNome());
                        } else {
                            System.out.println("Índice inválido!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida!");
                    }
                    break;
                case "0":
                    executando = false;
                    continue;
                default:
                    System.out.println("Opção inválida!");
            }

            while (clienteAtual != null && executando) {
                System.out.println("\n=== MENU DO PROGRAMA DE FIDELIDADE ===");
                System.out.println("1. Realizar Compra");
                System.out.println("2. Ver Saldo e Nível");
                System.out.println("3. Ativar Bônus de Feriado (Decorator)");
                System.out.println("4. Voltar para o menu principal");
                System.out.print("Escolha uma opção: ");
                String opcao = scanner.nextLine();

                switch (opcao) {
                    case "1":
                        System.out.print("Digite o valor da compra: R$ ");
                        try {
                            double valor = Double.parseDouble(scanner.nextLine());
                            clienteAtual.realizarCompra(valor);
                        } catch (NumberFormatException e) {
                            System.out.println("Valor inválido! Digite apenas números (ex: 50.0).");
                        }
                        break;
                    case "2":
                        System.out.println("--- STATUS ATUAL ---");
                        System.out.println("Cliente: " + clienteAtual.getNome());
                        System.out.println("Pontos: " + clienteAtual.getSaldoPontos());
                        System.out.println("Nível (Strategy): " + clienteAtual.getTierAtual());
                        break;
                    case "3":
                        clienteAtual.ativarBonusFeriado();
                        System.out.println("Bônus ativado! Próximas compras valem o dobro.");
                        break;
                    case "4":
                        clienteAtual = null;
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            }
        }
        
        scanner.close();

        System.out.println("\n-------------------------------------------");
        System.out.println("Desenvolvido por: Wiliam Mateus Weber");
        System.out.println("-------------------------------------------");
    }
}