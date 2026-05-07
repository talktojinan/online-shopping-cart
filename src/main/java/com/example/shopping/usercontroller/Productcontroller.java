package com.example.shopping.usercontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopping.usermodel.Productmodel;
import com.example.shopping.userrepository.Productrepo;
import com.example.shopping.userservice.Productservice;

@RestController
@RequestMapping("/product")
public class Productcontroller {
	


	    @Autowired
	    private Productservice productservice;

	    @PostMapping("/add")
	    public Productmodel addProduct(@RequestParam String name,
	                             @RequestParam int price,
	                             @RequestParam String image) {
	    	
               return productservice.addProduct(name,price,image);
	    }
	    
	    @GetMapping("/{id}")
	    public List<Productmodel> getproductmodel() {
	    	return productservice.getproduct();
	    }
	}


