package com.nayanda;



public class Produto {

    // Atributos privados e finais para garantir a imutabilidade
    private final int id;
    private final String nome;
    private final double preco;

    // Construtor para inicializar os atributos
    public Produto(int id, String nome, double preco) {
        if (id < 0) {
            throw new IllegalArgumentException("ID não pode ser negativo.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        }

        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    // Métodos getters para acessar os atributos
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    // Método para representação textual do objeto
    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Preço: R$" + preco;
    }
}
