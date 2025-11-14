package com.example.demo.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserProject;
import com.example.demo.repository.UserProjects;
import com.example.demo.service.UserProjectService;


@Service
public class UserProjectimp implements UserProjectService {
	
	@Autowired
	private UserProjects users;

	@Override
	public List<UserProject> getAll() {
		// TODO Auto-generated method stub
		return users.findAll();
	}

	@Override
	public UserProject push(UserProject user) {
		// TODO Auto-generated method stub
		return users.save(user);
	}

}
