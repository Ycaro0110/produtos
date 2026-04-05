package com.example.produtos.service;

import com.example.produtos.infrastructure.entity.ProdutoEntity;
import com.example.produtos.infrastructure.repository.ProdutoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoEntity saveProduct(ProdutoEntity produtoEntity) {
        if (produtoEntity.getPreco() == null) {
            throw new RuntimeException("Preencha o preço do produto");
        }

        return produtoRepository.save(produtoEntity);
    }

    public List<ProdutoEntity> searchProduct(String nome) {
        return produtoRepository.findByNomeLike(nome);
    }

    public void deleteProduct(Long id) {

        if(!produtoRepository.existsById(id)) {
            throw new RuntimeException("Produto não encontrado");
        }

        produtoRepository.deleteById(id);

    }

    public void updateProduct(Long id, ProdutoEntity produto) {

        ProdutoEntity produtoAntigo = produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("produto nao encontrado"));

        ProdutoEntity newProduct = ProdutoEntity.builder()
                .id(produto.getId())
                .nome(produto.getNome() != null ? produto.getNome() : produtoAntigo.getNome())
                .descricao(produto.getDescricao() != null ? produto.getDescricao() : produtoAntigo.getDescricao())
                .preco(produto.getPreco() != null ? produto.getPreco() : produtoAntigo.getPreco())
                .build();

        produtoRepository.saveAndFlush(newProduct);
    }

    public List<ProdutoEntity> findAll() {
        return produtoRepository.findAll();
    }

}
