package com.example.demo.resource;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.requestProductDTO;
import com.example.demo.entity.Product;
import com.example.demo.entity.Showcase;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.repositories.ShowcaseRepository;
import com.example.demo.service.ProductService;
import com.example.demo.service.ShowcaseService;

@RestController
@RequestMapping(value = "/v1/api/product")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@Autowired
	private ShowcaseService showcaseService;
	
	@GetMapping("/showcase")
	public ResponseEntity<Showcase> getListShowcase() {
		
		Showcase response = showcaseService.findListShowcase();
		
		return ResponseEntity.ok().body(response);
	}
	
	@PostMapping("/showcase")
	public ResponseEntity<Showcase> createShowcase() {
		
		Showcase response = this.showcaseService.createShowcase();
		
		return ResponseEntity.ok().body(response);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable UUID id) {
		
		Product response = this.productService.getProduct(id);
		
		return ResponseEntity.ok().body(response);
	}
	
	@PostMapping("/{id}")
	public ResponseEntity<Product> addNewProduct(@RequestBody requestProductDTO data, @PathVariable UUID id) {
		
		Product response = this.productService.addNewProduct(data, id);
		
		return ResponseEntity.ok().body(response);
	}
	
}
