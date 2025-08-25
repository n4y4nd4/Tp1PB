package com.nayanda;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        GerenciadorDeProdutos gerenciador = new GerenciadorDeProdutos();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            exibirMenu();
            try {
                System.out.print("Escolha uma opção: ");
                String entrada = scanner.nextLine();
                if (entrada.isBlank()) {
                    System.out.println("Entrada inválida. Por favor, digite um número.");
                    opcao = 0;
                    continue;
                }
                opcao = Integer.parseInt(entrada);

                switch (opcao) {
                    case 1:
                        adicionarProduto(gerenciador, scanner);
                        break;
                    case 2:
                        listarProdutos(gerenciador);
                        break;
                    case 3:
                        atualizarProduto(gerenciador, scanner);
                        break;
                    case 4:
                        removerProduto(gerenciador, scanner);
                        break;
                    case 5:
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                opcao = 0;
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
                opcao = 0;
            }
            System.out.println();
        } while (opcao != 5);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("=== Sistema de Gerenciamento de Produtos ===");
        System.out.println("1. Adicionar Produto");
        System.out.println("2. Listar Produtos");
        System.out.println("3. Atualizar Produto");
        System.out.println("4. Remover Produto");
        System.out.println("5. Sair");
        System.out.println("============================================");
    }

    private static void adicionarProduto(GerenciadorDeProdutos gerenciador, Scanner scanner) {
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();
        System.out.print("Digite o preço do produto: ");
        String precoStr = scanner.nextLine();
        try {
            double preco = Double.parseDouble(precoStr);
            gerenciador.adicionar(nome, preco);
            System.out.println("Produto adicionado com sucesso.");
        } catch (NumberFormatException e) {
            System.out.println("Entrada de preço inválida.");
        }
    }

    private static void listarProdutos(GerenciadorDeProdutos gerenciador) {
        List<Produto> produtos = gerenciador.listarTodos();
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            System.out.println("--- Lista de Produtos ---");
            for (Produto p : produtos) {
                System.out.println(p);
            }
        }
    }
    
    private static void atualizarProduto(GerenciadorDeProdutos gerenciador, Scanner scanner) {
        try {
            System.out.print("Digite o ID do produto para atualizar: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Digite o novo nome: ");
            String novoNome = scanner.nextLine();
            System.out.print("Digite o novo preço: ");
            double novoPreco = Double.parseDouble(scanner.nextLine());
            
            gerenciador.atualizar(id, novoNome, novoPreco);

            System.out.println("Produto atualizado com sucesso.");
        } catch (NumberFormatException e) {
            System.out.println("ID ou preço inválido.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void removerProduto(GerenciadorDeProdutos gerenciador, Scanner scanner) {
        try {
            System.out.print("Digite o ID do produto para remover: ");
            int id = Integer.parseInt(scanner.nextLine());
            if (gerenciador.remover(id)) {
                System.out.println("Produto com ID " + id + " removido com sucesso.");
            } else {
                System.out.println("Erro: Produto com ID " + id + " não encontrado.");
            }
        } catch (NumberFormatException e) {
            System.out.println("ID inválido.");
        }
    }
}