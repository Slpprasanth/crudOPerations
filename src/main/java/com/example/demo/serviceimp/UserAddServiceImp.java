package com.example.demo.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserAddress;
import com.example.demo.repository.UserAddressRepo;
import com.example.demo.service.UserAddressService;


@Service
public class UserAddServiceImp implements UserAddressService{
	
	@Autowired
	private UserAddressRepo userRepo;

	@Override
	public List<UserAddress> getAllAddress() {
		// TODO Auto-generated method stub
		return userRepo.findAll();
	}

	@Override
	public UserAddress addAddress(UserAddress userAd) {
		// TODO Auto-generated method stub
		return userRepo.save(userAd);
	}

}
