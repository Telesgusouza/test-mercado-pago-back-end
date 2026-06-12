package com.example.demo.service;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Showcase;
import com.example.demo.repositories.ShowcaseRepository;

@Service
public class ShowcaseService {

	@Autowired
	private ShowcaseRepository showcaseRepository;
	
	public Showcase createShowcase() {
		
		Showcase data = new Showcase(null, new ArrayList<>());
		Showcase response = this.showcaseRepository.save(data);
		
		return response;
	}
	
	public Showcase findListShowcase() {
		UUID id = UUID.fromString("505a5a1f-6d43-46f8-980c-c5dee7caaebd");
		
		Optional<Showcase> requestShowcaseOptional = this.showcaseRepository.findById(id);
		Showcase requestShowcase = requestShowcaseOptional.orElseThrow(() -> new RuntimeException("Error finding showcase by id."));
		
		return requestShowcase;
	}
}
