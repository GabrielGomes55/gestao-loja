package br.com.gestaoloja.estoque;

public class Variacao {
    
    private final String cor;
    private final Tamanho tamanho;
    

    private int disponivel;
    private int reservado;

    public Variacao(String cor, Tamanho tamanho){
        this.cor = cor;
        this.tamanho = tamanho;
    }

    public void adicionar(int quantidade){
        validarQuantidade(quantidade);
        disponivel += quantidade;
    }

    private void validarQuantidade(int quantidade){
        if (quantidade <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que zero");
        }
    }

    public String getCor(){return cor;}
    public Tamanho getTamanho(){return tamanho;}
    public int getDisponivel(){return disponivel;}
    public int getReservado(){return reservado;}
}
