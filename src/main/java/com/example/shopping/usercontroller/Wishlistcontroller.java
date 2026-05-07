package com.example.shopping.usercontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopping.usermodel.Wishlistmodel;
import com.example.shopping.userservice.Wishlistservice;

@RestController
@RequestMapping("/wishlist")
public class Wishlistcontroller {
	@Autowired
    private Wishlistservice wishlistService;
	
	 @GetMapping("/wishlist/{userid}")
     public List<Wishlistmodel> viewWishlist(@PathVariable Long userid) {
         return wishlistService.getWishlist(userid);
     }

    @PostMapping("/add")
    public String addToWishlist(@RequestParam Long userid,
                               @RequestParam Long productid) {

        wishlistService.addToWishlist(userid, productid);
        return "Added to wishlist";
        
        
       
}
}