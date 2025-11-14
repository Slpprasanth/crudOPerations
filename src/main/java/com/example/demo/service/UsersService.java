package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.UserData;

public interface UsersService {
	List<UserData> usersDetails();
	UserData addUserData(UserData user);
	

}
