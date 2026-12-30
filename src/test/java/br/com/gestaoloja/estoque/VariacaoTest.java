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


}
