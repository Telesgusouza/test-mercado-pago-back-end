package com.example.demo.entity;

import java.util.Objects;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table(name = "product_tb")
@Entity(name = "product_tb")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private UUID id;
	
	@Column(nullable = false, unique = true)
	private String namePhoto;
	
	@Column(nullable = false, unique = true)
	private String title;
	
	@Column(nullable = false, unique = false)
	private String description;
	
	@Column(nullable = false, unique = false)
	private Integer amount;
	
	@Column(nullable = false, unique = false)
	private Float value;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "showcase_id")
	private Showcase showcase;

	public Product() {
	}
	
	public Product(UUID id, String namePhoto, String title, String description, Integer amount, Float value) {
		super();
		this.id = id;
		this.namePhoto = namePhoto;
		this.title = title;
		this.description = description;
		this.amount = amount;
		this.value = value;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getNamePhoto() {
		return namePhoto;
	}

	public void setNamePhoto(String namePhoto) {
		this.namePhoto = namePhoto;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getAmount() {
		return amount;
	}

	public void setAmount(Integer amount) {
		this.amount = amount;
	}

	public Float getValue() {
		return value;
	}

	public void setValue(Float value) {
		this.value = value;
	}

	public Showcase getShowcase() {
		return showcase;
	}

	public void setShowcase(Showcase showcase) {
		this.showcase = showcase;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", namePhoto=" + namePhoto + ", title=" + title + ", description=" + description
				+ ", amount=" + amount + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(id, other.id);
	}
	
}
