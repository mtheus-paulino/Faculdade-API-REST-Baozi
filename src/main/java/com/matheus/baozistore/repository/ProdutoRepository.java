package com.matheus.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.matheus.baozistore.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}
