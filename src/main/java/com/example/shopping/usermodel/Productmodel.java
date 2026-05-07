package com.example.shopping.usermodel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Products")
public class Productmodel {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long productid;
@Column(nullable = false)
private String productname;
@Column(nullable = false)
private int price;
@Column(nullable=false)
private int stockquantity;
@Column(nullable=false)
private String image;


public Productmodel(){
	
}

public Productmodel(String productname,int price,int stockquantity,String image){
	this.productname=productname;
	this.price=price;
	this.stockquantity=stockquantity;
	this.image=image;}

public boolean isoutofstock() {
	return this.stockquantity<=0;
	
}

public String getstockstatus() {
	return stockquantity<=0? "Not available":"Available";
}


public int getStockquantity() {
	return stockquantity;
}

public void setStockquantity(int stockquantity) {
	this.stockquantity = stockquantity;
}

public long getProductid() {
	return productid;
}
public void setProductid(Long productid) {
	this.productid = productid;
}
public String getProductname() {
	return productname;
}

public void setProductname(String productname) {
	this.productname = productname;
}

public int getPrice() {
	return price;
}

public void setPrice(int price) {
	this.price = price;
}

public String getimage() {
	return image;
}

public void setimage(String image) {
	this.image=image;
}


}
