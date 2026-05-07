package com.example.shopping.usercontroller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopping.usermodel.Cartitemmodel;
import com.example.shopping.userservice.Cartservice;

@RestController
@RequestMapping("/cart")
public class Cartcontroller {
    
	@Autowired
    private Cartservice cartService;
	
    @PostMapping("/add")
    public String addToCart(@RequestParam Long userid,
                           @RequestParam Long productid,
                           @RequestParam int quantity) {

        cartService.addToCart(userid, productid, quantity);
        return "Item added to cart";
    }
	
    @GetMapping("/cart/{userid}")
    public List<Cartitemmodel> viewCart(@PathVariable Long userid) {
        return cartService.getCartItems(userid);
        
    }
	
	
}
