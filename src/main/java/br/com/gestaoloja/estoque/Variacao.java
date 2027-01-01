package br.com.gestaoloja.estoque;

import org.hibernate.annotations.Nationalized;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Variacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Nationalized
    private String cor;

    @Enumerated(EnumType.STRING)
    private Tamanho tamanho;

    private int disponivel;
    private int reservado;

    protected Variacao() {}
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
    public Long getId() { return id; }
    public String getCor(){return cor;}
    public Tamanho getTamanho(){return tamanho;}
    public int getDisponivel(){return disponivel;}
    public int getReservado(){return reservado;}
}
