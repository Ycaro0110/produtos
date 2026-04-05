package com.example.produtos.infrastructure.repository;

import com.example.produtos.infrastructure.entity.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<ProdutoEntity,Long> {

   public List<ProdutoEntity> findByNomeLike(String nome);

}
