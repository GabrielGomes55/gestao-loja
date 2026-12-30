package br.com.gestaoloja.estoque;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class ProdutoTest {

    @Test
    void somaODisponivelDeTodasAsVariacoes() {
        Produto produto = new Produto("Camiseta", new BigDecimal("59.90"));

        produto.adicionarVariacao("Preto", Tamanho.M).adicionar(5);
        produto.adicionarVariacao("Branco", Tamanho.G).adicionar(3);

        assertEquals(8, produto.getTotalDisponivel());
    }

    @Test
    void naoAceitaVariacaoRepetida() {
        Produto produto = new Produto("Camiseta", new BigDecimal("59.90"));
        produto.adicionarVariacao("Preto", Tamanho.M);

        assertThrows(IllegalStateException.class,
                () -> produto.adicionarVariacao("preto", Tamanho.M));
        assertEquals(1, produto.getVariacoes().size());
    }

    @Test
    void naoAceitaPrecoZero() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto("Camiseta", BigDecimal.ZERO));
    }

    @Test
    void naoAceitaNomeVazio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Produto(" ", new BigDecimal("59.90")));
    }

    @Test
    void precoInvalidoNaoAlteraOAtual() {
        Produto produto = new Produto("Camiseta", new BigDecimal("59.90"));

        assertThrows(IllegalArgumentException.class,
                () -> produto.alterarPreco(new BigDecimal("-1")));
        assertEquals(new BigDecimal("59.90"), produto.getPreco());
    }
}