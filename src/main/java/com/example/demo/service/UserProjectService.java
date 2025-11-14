package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.UserProject;

public interface UserProjectService {
	
	public List<UserProject> getAll();
	public UserProject push(UserProject user);

}
