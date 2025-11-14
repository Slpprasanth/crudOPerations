package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.UserAddress;
import com.example.demo.service.UserAddressService;
import java.util.*;

@RestController
@RequestMapping("/api")
public class UserAdController {
	@Autowired
	private UserAddressService userServe;
	
	@GetMapping
	public List<UserAddress> getData(){
		return userServe.getAllAddress();
	}
	@PostMapping
	public UserAddress postData(@RequestBody UserAddress user) {
		return userServe.addAddress(user);
	}
}
