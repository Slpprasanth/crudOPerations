package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.UserAddress;

public interface UserAddressRepo extends JpaRepository<UserAddress, Long>{
	

}
