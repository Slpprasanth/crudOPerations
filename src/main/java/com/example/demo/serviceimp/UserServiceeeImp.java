package com.example.demo.serviceimp;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserData;
import com.example.demo.repository.UserRepo;
import com.example.demo.service.UsersService;

@Service

public class UserServiceeeImp implements UsersService{
	
	@Autowired UserRepo repo;

	@Override
	public List<UserData> usersDetails() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public UserData addUserData(UserData user) {
		// TODO Auto-generated method stub
		return repo.save(user);
	}

}
