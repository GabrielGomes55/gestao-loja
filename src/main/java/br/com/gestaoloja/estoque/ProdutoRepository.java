package br.com.gestaoloja.estoque;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    @EntityGraph(attributePaths = "variacoes")
    List<Produto> findAllByOrderByNome();
}
