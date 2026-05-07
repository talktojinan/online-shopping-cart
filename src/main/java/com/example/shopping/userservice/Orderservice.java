package com.example.shopping.userservice;

	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import com.example.shopping.usermodel.*;
	import com.example.shopping.userrepository.*;

import jakarta.transaction.Transactional;

	@Service
	public class Orderservice {

	    @Autowired
	    private Orderrepo orderRepo;

	    @Autowired
	    private Cartitemrepo cartItemRepo;

	    @Autowired
	    private Userrepo userRepo;

	    @Autowired
	    private Productrepo productRepo;

	    @Autowired
	    private Productservice productService;

	    @Autowired
	    private Cartrepo cartRepo;
        
	    @Transactional
	    public void placeOrder(Long userid) {

	        Usermodel user = userRepo.findById(userid)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        Cartmodel cart = cartRepo.findByUser(user);

	        if (cart == null) {
	            throw new RuntimeException("Cart not found for user");
	        }

	        List<Cartitemmodel> items = cartItemRepo.findByCart(cart);

	        if (items == null || items.isEmpty()) {
	            throw new RuntimeException("Cart is empty");
	        
               }

	        for (Cartitemmodel item : items) {

	            Productmodel product = item.getProduct();
	          

	            if (product == null) {
	                throw new RuntimeException("Invalid product in cart item");
	            }
	            
	            
	            productService.reduceStock(product.getProductid(), item.getQuantity());

	            
	            Ordermodel order = new Ordermodel(user, product, item.getQuantity());
	            

	            orderRepo.save(order);
	        }

	       
	        cartItemRepo.deleteAll(items);
	    }

	    public List<Ordermodel> getUserOrders(Long userid) {
	        return orderRepo.findByUser_Userid(userid);
	    }
	}
