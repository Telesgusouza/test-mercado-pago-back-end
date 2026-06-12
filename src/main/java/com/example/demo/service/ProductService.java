package com.example.demo.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.requestProductDTO;
import com.example.demo.entity.Product;
import com.example.demo.entity.Showcase;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.repositories.ShowcaseRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private ShowcaseRepository showcaseRepository;
	
	public Product addNewProduct(requestProductDTO data, UUID id) {
	    Showcase showcase = showcaseRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Error finding showcase by id."));

	    Product newProduct = new Product(null, data.namePhoto(), data.title(), data.description(), data.amount(), data.value());
	    newProduct.setShowcase(showcase);

	    Product response = productRepository.save(newProduct);

	    showcase.getProduct().add(response);
	    showcaseRepository.save(showcase); // <- persistindo a relação

	    return response;
	}

	public Product getProduct(UUID id) {
		
		Product requestProduct = this.productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found"));
		
		return requestProduct;
	}
	
}
