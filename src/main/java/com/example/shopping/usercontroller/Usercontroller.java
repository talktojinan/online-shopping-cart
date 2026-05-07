package com.example.shopping.usercontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopping.usermodel.Usermodel;
import com.example.shopping.userservice.Userservice;

@RestController
@RequestMapping("/user")
public class Usercontroller {

	    @Autowired
	    private Userservice userservice;

	    @PostMapping("/add")
	    public Usermodel addUser(@RequestBody Usermodel model) {
	        return userservice.addUser(model);
	    }}

