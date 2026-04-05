package com.example.produtos.controller;


import com.example.produtos.infrastructure.entity.ProdutoEntity;
import com.example.produtos.service.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")

public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<ProdutoEntity> salvarProduto(@RequestBody ProdutoEntity produto) {

        return ResponseEntity.ok(produtoService.saveProduct(produto));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoEntity>> listarProduto() {
        return ResponseEntity.ok(produtoService.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        produtoService.deleteProduct(id);
        return ResponseEntity.accepted().build();
    }

    @PutMapping
    public ResponseEntity<ProdutoEntity> atualizarProduto(@RequestBody ProdutoEntity produto) {
        return ResponseEntity.ok(produtoService.saveProduct(produto));
    }

}
