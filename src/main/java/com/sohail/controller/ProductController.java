package com.sohail.controller;

import org.springframework.web.bind.annotation.RestController;

import com.sohail.entity.Product;
import com.sohail.entity.User;
import com.sohail.service.ProductService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
public class ProductController 
{
	private final ProductService productService;
	public ProductController(ProductService productService) { this.productService = productService;}
	
	
	@GetMapping("/searchProduct")
	public List<Product> searchProduct(@RequestParam String name) 
	{
		return productService.find(name);
	}
	
	@PostMapping("/addProduct")
	public boolean addProduct(@RequestBody Product product) 
	{	
		Product existingProduct = productService.findById(product.getName());
		if(existingProduct != null) return false;
		
		LocalDate productAddedDate = LocalDate.now();
		product.setProductAddedDate(productAddedDate);
		productService.save(product);
		return true;
		
	}
	
	@GetMapping("/allProducts")
	public List<Product> allProducts() {
		return productService.findAll();
	}
	
	@GetMapping("/myProducts")
	public List<Product> myProducts (@RequestParam String userId) {
		return productService.findByUserId(userId);
	}
	
	@DeleteMapping("/deleteProduct")
	public boolean deleteProduct(@RequestParam String name)
	{
		return productService.removeById(name);
	}
	
	@PutMapping("updateProduct/{name}")
	public boolean updateProduct(@PathVariable String name, @RequestBody Product product) {
		Product existingProduct = productService.findById(name);
		if(existingProduct == null) return false;
		
		if(product.getPrice() != null) existingProduct.setPrice(product.getPrice());
		existingProduct.setProductAddedDate(LocalDate.now());
		if(product.getProductDetails() != null) existingProduct.setProductDetails(product.getProductDetails());
		if(product.getProductImage() != null) existingProduct.setProductImage(product.getProductImage());
		
		productService.save(existingProduct);
		return true;
	}
	@GetMapping("/findById")
	public Product findById(@RequestParam String name) 
	{
		return productService.findById(name);
	}
	 
}
