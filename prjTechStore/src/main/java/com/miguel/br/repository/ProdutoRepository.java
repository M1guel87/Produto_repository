package com.miguel.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miguel.br.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}
