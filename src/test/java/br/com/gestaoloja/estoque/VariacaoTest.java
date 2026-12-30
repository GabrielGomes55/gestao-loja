package br.com.gestaoloja.estoque;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class VariacaoTest {
    @Test
    void adicionarAumentaODisponivel(){
        Variacao variacao = new Variacao("Preto", Tamanho.M);

        variacao.adicionar(5);
        assertEquals(5, variacao.getDisponivel());
        assertEquals(0, variacao.getReservado());
    }

    @Test
    void naoAdicionaQuantidadeNegativa(){
        Variacao variacao = new Variacao("Preto", Tamanho.M);
        
        assertThrows(IllegalArgumentException.class, () -> variacao.adicionar(-1));
        
        assertEquals(0, variacao.getDisponivel());
    }

    @Test
    void reservarPassaDoDisponivelParaOReservado(){
        Variacao variacao = new Variacao("Preto", Tamanho.M);
        variacao.adicionar(5);

        variacao.reservar(2);

        assertEquals(3, variacao.getDisponivel());
        assertEquals(2, variacao.getReservado());
    }

    @Test
    void naoReservaMaisDoQueODisponivel(){
        Variacao variacao = new Variacao("Preto", Tamanho.M);
        variacao.adicionar(5);
        assertThrows(IllegalStateException.class, () -> variacao.reservar(6));
        assertEquals(5, variacao.getDisponivel());
        assertEquals(0, variacao.getReservado());
    }

    
    @Test
    void naoDevolveMaisDoQueOReservado() {
        Variacao variacao = new Variacao("Preto", Tamanho.M);
        variacao.adicionar(5);
        variacao.reservar(2);

        assertThrows(IllegalStateException.class, () -> variacao.devolver(3));
        assertEquals(3, variacao.getDisponivel());
        assertEquals(2, variacao.getReservado());
    }

    @Test
    void condicionalDevolveTresEVendeDuas() {
        Variacao variacao = new Variacao("Preto", Tamanho.M);
        variacao.adicionar(5);
        variacao.reservar(5);

        variacao.devolver(3);
        variacao.venderReservado(2);

        assertEquals(3, variacao.getDisponivel());
        assertEquals(0, variacao.getReservado());
    }

}
