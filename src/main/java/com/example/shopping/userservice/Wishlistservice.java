package com.example.shopping.userservice;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.shopping.usermodel.Productmodel;
import com.example.shopping.usermodel.Usermodel;
import com.example.shopping.usermodel.Wishlistmodel;
import com.example.shopping.userrepository.Productrepo;
import com.example.shopping.userrepository.Userrepo;
import com.example.shopping.userrepository.Wishlistrepo;

@Service
public class Wishlistservice {

	    @Autowired
	    private Wishlistrepo wishlistRepo;

	    @Autowired
	    private Userrepo userRepo;

	    @Autowired
	    private Productrepo productRepo;

	    public void addToWishlist(Long userid, Long productid) {

	        Usermodel user = userRepo.findById(userid).orElseThrow();
	        Productmodel product = productRepo.findById(productid).orElseThrow(()-> new RuntimeException("Product not found"));
;

	       Optional< Wishlistmodel> existing = wishlistRepo.findByUser_useridAndProduct_productid(user.getUserid(),product.getProductid());
//	        Wish_list_model  existing = wishlistRepo.findByuserAndProduct(user,product);

	        if (existing.isEmpty()) {
	            Wishlistmodel wishlist = new Wishlistmodel();
	            wishlist.setUser(user);
	            wishlist.setProduct(product);
	            wishlistRepo.save(wishlist);
	
	        }
	        }
	    
	    public List<Wishlistmodel> getWishlist(Long userid) {

	    	
	        Usermodel user = userRepo.findById(userid).orElseThrow();

	        return wishlistRepo.findByUser(user);
	    }
		
}
