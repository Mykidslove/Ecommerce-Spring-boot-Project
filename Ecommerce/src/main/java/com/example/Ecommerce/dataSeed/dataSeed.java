package com.example.Ecommerce.dataSeed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.Ecommerce.Entity.Product;
import com.example.Ecommerce.Entity.ProductImage;
import com.example.Ecommerce.Repository.ProductRepo;

@Component
public class dataSeed implements CommandLineRunner {

    @Autowired
    private ProductRepo repo;

    @Override
    public void run(String... args) throws Exception {

        if (repo.count() == 0) {

            Product p1 = new Product(null, "Apple iPhone", 1000.0,
                    "Smart phone latest", "Apple Store", 56, 4, 120.7, "phone");

            ProductImage p1Img = new ProductImage("img1", "/upload/products/jpj11.png", p1);
            p1.setImages(List.of(p1Img));

            Product p2 = new Product(null, "Samsung Galaxy", 1200.0,
                    "Smart phone latest", "Amazon", 48, 5, 120.5, "phone");

            ProductImage p2Img = new ProductImage("img2", "/upload/products/jpj2.png", p2);
            p2.setImages(List.of(p2Img));
            

            Product p3 = new Product(null, "Apple iPad", 1000.0,
                    "Smart Ipad", "Apple Store", 56, 4, 120.7, "phone");

            ProductImage p3Img = new ProductImage("img1", "/upload/products/jpj3.png", p3);
            p3.setImages(List.of(p3Img));
            
            

            Product p4 = new Product(null, "Apple iPad", 1000.0,
                    "Smart Ipad", "Apple Store", 56, 4, 120.7, "phone");

            ProductImage p4Img = new ProductImage("img1", "/upload/products/jpj3.png", p4);
            p3.setImages(List.of(p4Img));
            

            Product p5 = new Product(null, "Apple iPad", 1000.0,
                    "Smart Ipad", "Apple Store", 56, 4, 120.7, "phone");

            ProductImage p5Img = new ProductImage("img1", "/upload/products/jpj4.png", p5);
            p4.setImages(List.of(p3Img));
            

            Product p6 = new Product(null, "Apple iPad", 1000.0,
                    "Smart Ipad", "Apple Store", 56, 4, 120.7, "phone");

            ProductImage p6Img = new ProductImage("img1", "/upload/products/jpj5.png", p6);
            p6.setImages(List.of(p6Img));
            

            repo.saveAll(List.of(p1, p2,p3,p4,p5,p6));

            System.out.println("Seeded demo products");
        } else {
            System.out.println("Products already exist");
        }
    }
}