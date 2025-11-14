package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.UserDepartment;

public interface UserDepService {
	public List<UserDepartment> getAll();
	public UserDepartment postData(UserDepartment user);
	
}
