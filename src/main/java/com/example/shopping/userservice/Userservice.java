package com.example.shopping.userservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.shopping.usermodel.Usermodel;
import com.example.shopping.userrepository.Userrepo;

@Service
public class Userservice {

	@Autowired
	private Userrepo userrepo;


	    public Usermodel addUser(Usermodel usermodel) {
	        Usermodel user = new Usermodel();
	        user.setUsername(usermodel.getUsername());
	        return userrepo.save(user);
	        
	       
	    
	}


}
