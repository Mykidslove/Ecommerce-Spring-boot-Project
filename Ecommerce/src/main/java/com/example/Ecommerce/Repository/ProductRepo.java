package com.example.Ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.example.Ecommerce.Entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product ,Long>,JpaSpecificationExecutor<Product> {

}
