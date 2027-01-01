package br.com.gestaoloja.estoque;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Nationalized;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Nationalized
    private String nome;

    @Column(precision = 10, scale = 2)
    private BigDecimal preco;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "produto_id", nullable = false)
    private List<Variacao> variacoes = new ArrayList<>();

    protected Produto() {}

    public Produto(String nome, BigDecimal preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome e obrigatorio");
        }
        validarPreco(preco);
        this.nome = nome;
        this.preco = preco;
    }

    public void alterarPreco(BigDecimal novoPreco) {
        validarPreco(novoPreco);
        this.preco = novoPreco;
    }

    public Variacao adicionarVariacao(String cor, Tamanho tamanho) {
        for (Variacao variacao : variacoes) {
            if (variacao.getCor().equalsIgnoreCase(cor) && variacao.getTamanho() == tamanho) {
                throw new IllegalStateException("Essa variacao ja existe");
            }
        }
        Variacao nova = new Variacao(cor, tamanho);
        variacoes.add(nova);
        return nova;
    }

    public int getTotalDisponivel() {
        int total = 0;
        for (Variacao variacao : variacoes) {
            total += variacao.getDisponivel();
        }
        return total;
    }

    private void validarPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preco deve ser maior que zero");
        }
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }
    public List<Variacao> getVariacoes() { return List.copyOf(variacoes); }
}