package com.example.shopping.userservice;



import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.shopping.usermodel.Cartitemmodel;
import com.example.shopping.usermodel.Cartmodel;
import com.example.shopping.usermodel.Productmodel;
import com.example.shopping.usermodel.Usermodel;
import com.example.shopping.userrepository.Cartitemrepo;
import com.example.shopping.userrepository.Cartrepo;
import com.example.shopping.userrepository.Productrepo;
import com.example.shopping.userrepository.Userrepo;

@Service
public class Cartservice {

	    @Autowired
	    private Cartrepo cartRepo;

	    @Autowired
	    private Cartitemrepo cartItemRepo;
	    
	    @Autowired
	    private Productrepo productRepo;

	    @Autowired
	    private Userrepo userRepo;
	    
	    public Cartmodel getOrCreateCart(Long userid) {
	    	
	        Usermodel user = userRepo.findById(userid).orElseThrow();
	        
	        Cartmodel cart = cartRepo.findByUser(user);

	        if (cart == null) {
	            cart = new Cartmodel(user);
	            cartRepo.save(cart);
	        }

	        return cart;
	        
	    }  

	    public void addToCart(Long userid, Long productid, int quantity) {
	        Cartmodel cart = getOrCreateCart(userid);
	        Productmodel product = productRepo.findById(productid).orElseThrow();
	        
	        

	       
	        Cartitemmodel item = cartItemRepo.findByCartAndProduct(cart, product);
	        
	        if(item==null) {
	        	item=new Cartitemmodel();
	        	item.setCart(cart);
	        	item.setProduct(product);
	        	item.setQuantity(quantity);
	        }
	        else {
	        
	        	int newquantity=item.getQuantity()+quantity;
	        	if (product.getStockquantity() < newquantity) { 
	        		throw new RuntimeException( "Only " + product.getStockquantity() + " items available" ); 
	        		
	        	}
	        
	        item.setQuantity(newquantity);
	        
	        }

	        cartItemRepo.save(item);
	    }
	    
	    
	    public List<Cartitemmodel> getCartItems(Long userid) {

	        Usermodel user = userRepo.findById(userid).orElseThrow();
	        Cartmodel cart = cartRepo.findByUser(user);
	        
	        if (cart == null) {
	            return new ArrayList<>();
	        }

	        return cartItemRepo.findByCart(cart);
	    }
	}
	

