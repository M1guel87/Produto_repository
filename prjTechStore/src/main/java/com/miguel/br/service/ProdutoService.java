package com.miguel.br.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.miguel.br.entity.Produto;
import com.miguel.br.repository.ProdutoRepository;

@Service
public class ProdutoService {
	
	private final ProdutoRepository produtoRepository;
	
	public ProdutoService(ProdutoRepository produtorepository) {
		this.produtoRepository = produtorepository;
	}
	
	public Produto salvar(Produto produto) {
		return produtoRepository.save(produto);
	}
	
	public Produto getProdutobyId(Long id) {
		return produtoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado"));
	}
	
	public List<Produto> getAllProdutos(){
		return produtoRepository.findAll();
	}
	
	public void deleteProduto(Long id) {
		produtoRepository.deleteById(id);
	}
	

}
