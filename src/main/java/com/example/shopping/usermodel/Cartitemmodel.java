package com.example.shopping.usermodel;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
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
@Table (name="cartitem",uniqueConstraints= {@UniqueConstraint(columnNames= {"cart_id", "product_id"})})
public class Cartitemmodel {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long cartitemid;
@Column(nullable = false)
private int quantity;


public Cartitemmodel(){
	
}

public Cartitemmodel(Cartmodel cart,Productmodel product,int quantity){
	this.cart=cart;
	this.product=product;
	this.quantity=quantity;
}
@JsonIgnore
@ManyToOne(fetch = FetchType.EAGER)
@JoinColumn(name="cart_id")
private Cartmodel cart;

@ManyToOne
@JoinColumn(name="product_id")
private Productmodel product;



public Long getCartitemid() {
	return cartitemid;
}

public void setCartitemid(Long cartitemid) {
	this.cartitemid = cartitemid;
}

public int getQuantity() {
	return quantity;
}

public void setQuantity(int quantity) {
	this.quantity = quantity;
}

public Cartmodel getCart() {
	return cart;
}

public void setCart(Cartmodel cart) {
	this.cart = cart;
}

public Productmodel getProduct() {
	return product;
}

public void setProduct(Productmodel product) {
	this.product = product;
}

}
