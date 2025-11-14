package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.UserProject;
import com.example.demo.service.UserProjectService;

@RestController
@RequestMapping("/proapi")
public class UserProjectImpl {
	@Autowired
	private UserProjectService serve;
	
	@GetMapping
	public List<UserProject> data(){
		return serve.getAll();
	}
	
	@PostMapping
	public UserProject post(UserProject user) {
		return serve.push(user);
	}

}
