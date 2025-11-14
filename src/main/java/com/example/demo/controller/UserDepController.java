package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.UserDepartment;
import com.example.demo.service.UserDepService;

@RestController
@RequestMapping("/depapi")
public class UserDepController {
	
	@Autowired
	private UserDepService service;
	
	@GetMapping
	public List<UserDepartment> alldata(){
		return service.getAll();
	}
	
	
	@PostMapping
	public UserDepartment push(@RequestBody UserDepartment user) {
		return service.postData(user);
	}
	

}
