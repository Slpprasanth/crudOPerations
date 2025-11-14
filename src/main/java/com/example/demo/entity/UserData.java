package com.example.demo.entity;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String userName;
    private String userPswd;

    @OneToOne(mappedBy = "data", cascade = CascadeType.ALL)
    @JsonManagedReference
//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "address_id")
    private UserAddress address;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dept_id")
    @JsonBackReference
//    @OneToMany(mappedBy = "userData", cascade = CascadeType.ALL)
    private UserDepartment department;
    
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "employee_project",
        joinColumns = @JoinColumn(name = "emp_id"),
        inverseJoinColumns = @JoinColumn(name = "project_id")
    )
    @JsonIgnore
    private Set<UserProject> projects;
}
