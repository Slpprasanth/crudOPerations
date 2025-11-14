package com.example.demo.entity;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="user_project")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class UserProject {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long userId;
	
	private String projectName;
	
	@ManyToMany(mappedBy = "projects", cascade = CascadeType.ALL)
	@JsonIgnore
    private Set<UserData> employees;

}
