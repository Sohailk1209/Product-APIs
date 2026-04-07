package com.sohail.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sohail.entity.Product;
import com.sohail.repo.ProductRepo;

@Service
public class ProductService 
{
	private final ProductRepo productRepo;
	public ProductService(ProductRepo productRepo) { this.productRepo = productRepo;}
	
	
	public List<Product> find(String name) {
		return productRepo.findByNameLike(name + "%");
	}
	
	public Product findById(String name) {
		return productRepo.findById(name).orElse(null);
	}


	public void save(Product product) {
		productRepo.save(product);
	}


	public List<Product> findAll() {
		return productRepo.findAllByOrderByProductAddedDateAsc();
	}


	public List<Product> findByUserId(String userId) {
		return productRepo.findByUserId(userId);
	}


	public boolean removeById(String name) {
		Product existingProduct = productRepo.findById(name).orElse(null);
		if(existingProduct == null) return false;
		productRepo.deleteById(name);
		return true;
		
	}
	
}
