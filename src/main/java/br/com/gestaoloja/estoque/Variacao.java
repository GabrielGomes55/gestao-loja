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

    public void reservar(int quantidade){
        validarQuantidade(quantidade);
        if(quantidade > disponivel){
            throw new IllegalStateException("Estoque insuficiente");
        }
        disponivel -= quantidade;
        reservado += quantidade;
    }

    public void devolver(int quantidade){
        validarQuantidade(quantidade);
        validarReserva(quantidade);
        reservado -=quantidade;
        disponivel +=quantidade;
    }

    public void venderReservado(int quantidade){
        validarQuantidade(quantidade);
        validarReserva(quantidade);
        reservado -=quantidade;
    }

    private void validarQuantidade(int quantidade){
        if (quantidade <= 0){
            throw new IllegalArgumentException("A quantidade deve ser maior que zero");
        }
    }

    private void validarReserva(int quantidade){
        if(quantidade > reservado){
            throw new IllegalStateException("Quantidade maior que a reservada");
        }
    }

    public String getCor(){return cor;}
    public Tamanho getTamanho(){return tamanho;}
    public int getDisponivel(){return disponivel;}
    public int getReservado(){return reservado;}
}
