package br.com.treinamento.produtosapi.controller;

import br.com.treinamento.produtosapi.model.Produto;
import br.com.treinamento.produtosapi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController // Recebe requisições REST
@RequestMapping("produtos") // Informa URL Base deste Controller
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public  Produto salvar(@RequestBody Produto produto){
        System.out.println("Produto recebido: " + produto);
        var id = UUID.randomUUID().toString();
        produto.setCodigo(id);
        produtoRepository.save(produto);
        return produto;
    }
}
