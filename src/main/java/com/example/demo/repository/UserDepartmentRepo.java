package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.UserDepartment;

public interface UserDepartmentRepo extends JpaRepository<UserDepartment, Long>{

}
