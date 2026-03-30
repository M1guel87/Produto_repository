package com.miguel.br.controllers;


import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.miguel.br.entity.Produto;
import com.miguel.br.service.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
	
	private final ProdutoService produtoService;
	
	@Autowired
	public ProdutoController(ProdutoService produtoService) {	
		this.produtoService = produtoService;
	}
	
	@GetMapping("/home")
	public String paginaInicial() {
		return "index";
	}
	
	@PostMapping
	public ResponseEntity<Produto> createProduto(@RequestPart("produto") 
	Produto produto, @RequestPart("image") MultipartFile image) throws IOException{
		
		produto.setImage(image.getBytes());
		
		Produto produtoSalvo = produtoService.salvar(produto);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
	}
	
	@GetMapping("/{id}")
	public Produto getProdutobyId(@PathVariable Long id) {
	    return produtoService.getProdutobyId(id);
	}
	
	@GetMapping
	public List<Produto> getAllProdutos(){
		return produtoService.getAllProdutos();
	}
	@DeleteMapping("/{id}")
	public void deleteProduto(Long id) {
		produtoService.deleteProduto(id);
	}
	
}
