package com.example.shopping.userrepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shopping.usermodel.Cartmodel;
import com.example.shopping.usermodel.Usermodel;

public interface Cartrepo extends JpaRepository<Cartmodel,Long>{

	Cartmodel findByUser(Usermodel user);
	
}
