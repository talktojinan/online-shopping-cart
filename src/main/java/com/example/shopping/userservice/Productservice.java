package com.example.shopping.userservice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.shopping.usermodel.Productmodel;
import com.example.shopping.userrepository.Productrepo;

@Service

public class Productservice {

	    @Autowired
	    private Productrepo productRepo;

	    public Productmodel addProduct(String name, int price,String image) {

	        Productmodel product = new Productmodel();
	        product.setProductname(name);
	        product.setPrice(price);
	        product.setimage(image);

	        return productRepo.save(product);

	        
	    }
	    
	    public List<Productmodel> getproduct() {
	    	return productRepo.findAll();
	    }


	    public void reduceStock(Long productid, int quantity) {

	        Productmodel product = productRepo.findById(productid)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        if (product.getStockquantity() < quantity) {
	            throw new RuntimeException(
	                "Not enough stock for product: " + product.getProductname()
	            );
	        }
	      

	        product.setStockquantity(product.getStockquantity() - quantity);
	        productRepo.save(product);
	    }


}