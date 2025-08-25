package com.nayanda;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GerenciadorDeProdutosTest {

    private GerenciadorDeProdutos gerenciador;

    @BeforeEach
    void setUp() {
        gerenciador = new GerenciadorDeProdutos();
    }

    @Test
    void testAdicionarProduto() {
        gerenciador.adicionar("Mouse Gamer", 150.0);
        List<Produto> produtos = gerenciador.listarTodos();
        
        assertEquals(1, produtos.size());
        assertEquals("Mouse Gamer", produtos.get(0).getNome());
        assertEquals(150.0, produtos.get(0).getPreco(), 0.001);
    }

    @Test
    void testAdicionarProdutoComValoresInvalidos() {
        Throwable exceptionNomeVazio = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.adicionar("", 100.0);
        });
        assertEquals("Nome do produto não pode ser vazio.", exceptionNomeVazio.getMessage());

        Throwable exceptionPrecoNegativo = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.adicionar("Teclado", -50.0);
        });
        assertEquals("Preço não pode ser negativo.", exceptionPrecoNegativo.getMessage());
    }

    @Test
    void testListarProdutosVazio() {
        List<Produto> produtos = gerenciador.listarTodos();
        assertTrue(produtos.isEmpty());
    }
    
    @Test
    void testBuscarProdutoExistente() {
        Produto p1 = gerenciador.adicionar("Monitor", 800.0);
        gerenciador.adicionar("Webcam", 250.0);
        
        assertNotNull(gerenciador.buscarPorId(p1.getId()));
        assertEquals("Monitor", gerenciador.buscarPorId(p1.getId()).getNome());
    }

    @Test
    void testBuscarProdutoInexistente() {
        assertNull(gerenciador.buscarPorId(999));
    }

    @Test
    void testAtualizarProdutoExistente() {
        Produto p1 = gerenciador.adicionar("Monitor", 800.0);
        
        gerenciador.atualizar(p1.getId(), "Monitor 4K", 1200.0);
        
        Produto produtoAtualizado = gerenciador.buscarPorId(p1.getId());
        assertNotNull(produtoAtualizado);
        assertEquals("Monitor 4K", produtoAtualizado.getNome());
        assertEquals(1200.0, produtoAtualizado.getPreco(), 0.001);
    }
    
    @Test
    void testAtualizarProdutoInexistente() {
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.atualizar(999, "Produto Inexistente", 100.0);
        });
        assertEquals("Erro: Produto com ID 999 não encontrado.", exception.getMessage());
    }

    // TESTE CORRIGIDO E SEPARADO
    @Test
    void testAtualizarProdutoComNomeVazio() {
        Produto produto = gerenciador.adicionar("Produto para atualizar", 100.0);
        Throwable exceptionNomeVazio = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.atualizar(produto.getId(), "", 100.0);
        });
        assertEquals("Nome do produto não pode ser vazio.", exceptionNomeVazio.getMessage());
    }

    // NOVO TESTE SEPARADO
    @Test
    void testAtualizarProdutoComPrecoNegativo() {
        Produto produto = gerenciador.adicionar("Produto para atualizar", 100.0);
        Throwable exceptionPrecoNegativo = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.atualizar(produto.getId(), "Teclado", -50.0);
        });
        assertEquals("Preço não pode ser negativo.", exceptionPrecoNegativo.getMessage());
    }


    @Test
    void testRemoverProdutoExistente() {
        Produto p1 = gerenciador.adicionar("Monitor", 800.0);
        
        boolean removido = gerenciador.remover(p1.getId());
        
        assertTrue(removido);
        assertEquals(0, gerenciador.listarTodos().size());
        assertNull(gerenciador.buscarPorId(p1.getId()));
    }

    @Test
    void testRemoverProdutoInexistente() {
        boolean removido = gerenciador.remover(999);
        assertFalse(removido);
    }

    @Test
    void testIntegridadeDaLista() {
        gerenciador.adicionar("Produto A", 10.0);
        gerenciador.adicionar("Produto B", 20.0);
        
        List<Produto> produtos = gerenciador.listarTodos();
        
        produtos.clear();

        assertEquals(2, gerenciador.listarTodos().size());
    }
}