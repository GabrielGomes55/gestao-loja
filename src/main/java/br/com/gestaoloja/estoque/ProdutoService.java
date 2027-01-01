package br.com.gestaoloja.estoque;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }
 
    @Transactional
    public ProdutoResposta cadastrar(NovoProduto dados) {
        Produto produto = new Produto(dados.nome(), dados.preco());
        for (NovoProduto.Item item : dados.variacoes()) {
            Variacao variacao = produto.adicionarVariacao(item.cor(), item.tamanho());
            if (item.quantidade() != 0) {
                variacao.adicionar(item.quantidade());
            }
        }
        return ProdutoResposta.de(repository.save(produto));
    }

    @Transactional(readOnly = true)
    public List<ProdutoResposta> listar() {
        return repository.findAllByOrderByNome().stream()
                .map(ProdutoResposta::de)
                .toList();
    }
}