package com.example.Ecommerce.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ecommerce.Entity.Product;
import com.example.Ecommerce.Service.ProductService;

@RestController
@RequestMapping("products/api")
public class ProductController {
	
	@Autowired
	ProductService service;
	
	@GetMapping
	public Map<String,Object> getAllProducts(@RequestParam(defaultValue="0")int page,@RequestParam(defaultValue="3")int size){
		
		
		
		return service.getAllProducts(page,size);
	}
	
	@GetMapping("/{id}")
  public Product getProductById(@PathVariable Long id) {
	  
	  return service.getProductById(id);
	  
  }
	
	@GetMapping("/search")
	public List<Product> searchProduct(@RequestParam(required=false)  String category,@RequestParam(required=false) Double minprice,@RequestParam(required=false) Double maxprice,@RequestParam(required=false) String keyword){
		return service.SearchProduct(category, minprice, maxprice, keyword);
	}
	

}
