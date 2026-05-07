package com.example.shopping.userrepository;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.shopping.usermodel.Ordermodel;

public interface Orderrepo extends JpaRepository<Ordermodel, Long> 
{

	    List<Ordermodel> findByUser_Userid(Long userid);
}

