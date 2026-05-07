package com.example.shopping.usercontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.shopping.usermodel.Ordermodel;
import com.example.shopping.userservice.Orderservice;

	@RestController
	@RequestMapping("/orders")
	public class Ordercontroller {

	    @Autowired
	    private Orderservice orderService;

	  
	    @PostMapping("/place/{userid}")
	    public String placeOrder(@PathVariable Long userid) {
	        orderService.placeOrder(userid);
	        return "Order placed successfully";
	    }

	    
	    @GetMapping("/{userid}")
	    public List<Ordermodel> getOrders(@PathVariable Long userid) {
	        return orderService.getUserOrders(userid);
	    }
	}

