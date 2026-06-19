package com.examle.Ecommerse.Dto;

import java.util.List;

public class ProductDto {
	
	    private Long id;
	    private String name;
	    private String description;
	    private Double price;
	    private String category;

	    // Optional: if you want reviews inside product response
	    private List<ProductReviewDto> reviews;

	    // getters and setters
	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

	    public Double getPrice() {
	        return price;
	    }

	    public void setPrice(Double price) {
	        this.price = price;
	    }

	    public String getCategory() {
	        return category;
	    }

	    public void setCategory(String category) {
	        this.category = category;
	    }

	    public List<ProductReviewDto> getReviews() {
	        return reviews;
	    }

	    public void setReviews(List<ProductReviewDto> reviews) {
	        this.reviews = reviews;
	    }
	}


