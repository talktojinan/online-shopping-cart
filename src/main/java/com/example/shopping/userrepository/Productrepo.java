package com.example.shopping.userrepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shopping.usermodel.Productmodel;

public interface Productrepo extends JpaRepository<Productmodel,Long> {

}
