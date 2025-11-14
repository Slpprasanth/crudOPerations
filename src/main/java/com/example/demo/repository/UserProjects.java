package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.UserProject;

public interface UserProjects extends JpaRepository<UserProject, Long>{

}
