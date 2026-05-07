package com.example.shopping.userrepository;




import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shopping.usermodel.Cartitemmodel;
import com.example.shopping.usermodel.Cartmodel;
import com.example.shopping.usermodel.Productmodel;

public interface Cartitemrepo extends JpaRepository<Cartitemmodel,Long> {
	

    Cartitemmodel findByCartAndProduct(Cartmodel cart, Productmodel product);

    List<Cartitemmodel> findByCart(Cartmodel cart);
}

