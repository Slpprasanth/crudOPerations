package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.UserData;
import com.example.demo.service.UsersService;

@RestController
@RequestMapping("/users")
public class Controller {
	
	@Autowired
	private UsersService userService;
	
	@GetMapping("/add")
	public List<UserData> getData(){
		return userService.usersDetails();
	}
	
	@PostMapping("/add")
	public UserData sendData(@RequestBody UserData user) {
//		System.out.println("Received: " + user.getUserName() + " / " + user.getUserPswd());
//		System.out.println("Received: " + user.getUserName() + " / " + user.getUserPswd());
		return userService.addUserData(user);
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handle(Exception e) {
	    return ResponseEntity.badRequest().body(e.getMessage());
	}


}
