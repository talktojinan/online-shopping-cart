package com.example.shopping.usermodel;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Cartmodel {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long cartid;
	    
		
		@OneToOne
	    @JoinColumn(name = "userid", nullable=false, unique = true)
	    private Usermodel user;
		
		
		@OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
		private List<Cartitemmodel> items;
		
		public Cartmodel(){
			
		}
		public Cartmodel(Usermodel user){
			this.user=user;
		}
		
		public Long getCartid() {
			return cartid;
		}

		public void setCartid(Long cartid) {
			this.cartid = cartid;
		}

         public Usermodel getUser() {
			
			return user;
		}

		public void setUser(Usermodel user) {
			this.user = user;
		}
		
		
        
		public List<Cartitemmodel> getItems() {
		    return items;
		}

		public void setItems(List<Cartitemmodel> items) {
		    this.items = items;
		}
		
	}

