package br.com.gestaoloja.estoque;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Produto {
    private final String nome;
    private BigDecimal preco;
    private final List<Variacao> variacoes = new ArrayList<>();

    public Produto(String nome, BigDecimal preco){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("O nome e obrigatorio");
        }
        validarPreco(preco);
        this.nome = nome;
        this.preco = preco;
    }

    public void alterarPreco(BigDecimal novoPreco){
        validarPreco(novoPreco);
        this.preco = novoPreco;
    }
    
    public Variacao adicionarVariacao(String cor, Tamanho tamanho){
        for(Variacao variacao : variacoes){
            if(variacao.getCor().equalsIgnoreCase(cor) && variacao.getTamanho() == tamanho){
                throw new IllegalStateException("Essa variacao ja existe");
            } 
        }
        Variacao nova = new Variacao(cor, tamanho);
        variacoes.add(nova);
        return nova;
    }

    public int getTotalDisponivel(){
        int total = 0;
        for (Variacao variacao: variacoes){
            total+= variacao.getDisponivel();
        }
        return total;
    }
    
    private void validarPreco(BigDecimal preco){
        if(preco == null || preco.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("O preco deve ser maior que zero");
        }
    }

    public String getNome(){return nome;}
    public BigDecimal getPreco(){return preco;}
    public List<Variacao> getVariacoes(){return List.copyOf(variacoes);}

}
