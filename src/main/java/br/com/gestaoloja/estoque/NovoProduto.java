package br.com.gestaoloja.estoque;

import java.math.BigDecimal;
import java.util.List;

public record NovoProduto(String nome, BigDecimal preco, List<Item> variacoes){
    public record Item(String cor, Tamanho tamanho, int quantidade){}
}
