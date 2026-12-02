package br.com.treinamento.produtosapi.repository;

import br.com.treinamento.produtosapi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, String> {
}
