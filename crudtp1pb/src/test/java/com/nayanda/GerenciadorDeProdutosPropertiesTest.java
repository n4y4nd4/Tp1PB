package com.nayanda;

import static org.junit.jupiter.api.Assertions.assertEquals;

import net.jqwik.api.Arbitraries;
import net.jqwik.api.Arbitrary;
import net.jqwik.api.ForAll;
import net.jqwik.api.Label;
import net.jqwik.api.Property;
import net.jqwik.api.Provide;

class GerenciadorDeProdutosPropertiesTest {

    @Property
    @Label("Deve adicionar produtos com dados aleatorios e consistentes")
    void testAdicionarProdutosComDadosAleatorios(
        @ForAll("nomesValidos") String nome, 
        @ForAll("precosValidos") double preco
    ) {
        GerenciadorDeProdutos gerenciador = new GerenciadorDeProdutos();
        
        gerenciador.adicionar(nome, preco);
        
        assertEquals(1, gerenciador.listarTodos().size());
        assertEquals(nome, gerenciador.listarTodos().get(0).getNome());
        assertEquals(preco, gerenciador.listarTodos().get(0).getPreco(), 0.01);
    }

    @Provide
    Arbitrary<String> nomesValidos() {
        return Arbitraries.strings().withCharRange('a', 'z').ofMinLength(1).ofMaxLength(50);
    }

    @Provide
    Arbitrary<Double> precosValidos() {
        return Arbitraries.doubles().between(0.01, 10000.0);
    }
}