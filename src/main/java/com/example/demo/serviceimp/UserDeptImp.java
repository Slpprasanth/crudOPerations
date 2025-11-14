package com.example.demo.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserDepartment;
import com.example.demo.repository.UserDepartmentRepo;
import com.example.demo.service.UserDepService;


@Service

public class UserDeptImp implements UserDepService{
	
	@Autowired
	private UserDepartmentRepo users;

	@Override
	public List<UserDepartment> getAll() {
		// TODO Auto-generated method stub
		return users.findAll();
	}

	@Override
	public UserDepartment postData(UserDepartment user) {
		// TODO Auto-generated method stub
		return users.save(user);
	}

}
