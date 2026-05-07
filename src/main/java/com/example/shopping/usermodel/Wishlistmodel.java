package com.example.shopping.usermodel;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "product_id"})
})
public class Wishlistmodel {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long wishlistid;


		@ManyToOne(fetch = FetchType.EAGER)
	    @JoinColumn(name = "user_id",nullable=false)
	    private Usermodel user;

	    @ManyToOne(fetch = FetchType.EAGER)
	    @JoinColumn(name = "product_id",nullable=false)
	    private Productmodel product;
	    
	    public Wishlistmodel(){
	    	
	    }
	    
	    public Wishlistmodel(Long wishlistid){
	    	this.wishlistid=wishlistid;
	    }
	    public Wishlistmodel(Usermodel user){
	    	this.user=user;
	    }
	    
	    public Wishlistmodel(Productmodel product){
	    	this.product=product;
	    }
	    
	    public Long getWishlistid() {
			return wishlistid;
		}

		public void setWishlistid(Long wishlistid) {
			this.wishlistid = wishlistid;
		}

		public Usermodel getUser() {
			return user;
		}

		public void setUser(Usermodel user) {
			this.user = user;
		}

		public Productmodel getProduct() {
			return product;
		}

		public void setProduct(Productmodel product) {
			this.product = product;
		}

	
}
