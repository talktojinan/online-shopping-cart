package com.example.shopping.userrepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.shopping.usermodel.Usermodel;



public interface Userrepo extends JpaRepository <Usermodel,Long>
{

}
