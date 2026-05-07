package com.example.shopping.usermodel;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Users")
public class Usermodel {
@Id
@GeneratedValue (strategy= GenerationType.IDENTITY)
private Long  userid;

@Column(nullable = false)
private String username;

public Usermodel(){
	
}
public Usermodel(String username){
	
	this.username=username;
	
}
public Long getUserid() {
	return userid;
}
public void setUserid(Long userid) {
	this.userid = userid;
}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}


}
