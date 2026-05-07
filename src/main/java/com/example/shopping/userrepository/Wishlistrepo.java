package com.example.shopping.userrepository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shopping.usermodel.Usermodel;
import com.example.shopping.usermodel.Wishlistmodel;

public interface Wishlistrepo extends JpaRepository<Wishlistmodel,Long>{


   Optional< Wishlistmodel> findByUser_useridAndProduct_productid(Long userid, Long productid);
  //    Wish_listmodel findByUserAndProduct(Use_rmodel User,Product_model product);

    
    List<Wishlistmodel> findByUser(Usermodel user);

	
}


