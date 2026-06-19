package com.example.Ecommerce.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.example.Ecommerce.Entity.Product;
import com.example.Ecommerce.Repository.ProductRepo;
import com.example.Ecommerce.spec.ProductSpecification;

@Service
public class ProductService {
	
	@Autowired
	ProductRepo repo;
	
//	@Autowired
//	ProductSpecification productspecification;

	public Map<String, Object> getAllProducts(int page,int size){
		Pageable pageable=PageRequest.of(page, size);
		Page<Product> products=repo.findAll(pageable);
		Map<String,Object>response=new HashMap<>();
		response.put("products",products.getContent());
		response.put("totalProducts", products.getTotalElements());
		return response;
	}
	
	public Product getProductById(Long id) {
		return repo.findById(id).orElseThrow(()->new RuntimeException("product not found this id:" +id));
	}

	public List<Product> SearchProduct(String category,Double minprice, Double maxprice,String keyword) {
		
		Specification<Product> spec=Specification.where(ProductSpecification.hasCategory(category).and(ProductSpecification
				.priceBetween(minprice,maxprice)).and(ProductSpecification.hasNameDescriptionLike(keyword)));
				
		
		return repo.findAll(spec);
	}
	
	
}
