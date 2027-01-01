package br.com.gestaoloja.estoque;

import java.math.BigDecimal;
import java.util.List;

public record ProdutoResposta(Long id, String nome, BigDecimal preco, int totalDisponivel, List<Item> variacoes) {
    public record Item(Long id, String cor, Tamanho tamanho, int disponivel, int reservado) {}

    public static ProdutoResposta de(Produto produto) {
        List<Item> itens = produto.getVariacoes().stream()
                .map(v -> new Item(v.getId(), v.getCor(), v.getTamanho(), v.getDisponivel(), v.getReservado()))
                .toList();
        return new ProdutoResposta(produto.getId(), produto.getNome(), produto.getPreco(),
                produto.getTotalDisponivel(), itens);
    }
}