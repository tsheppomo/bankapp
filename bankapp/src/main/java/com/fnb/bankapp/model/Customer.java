package com.fnb.bankapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
    private String name;
    private String email;
    private String dept;

    //Getters and setters
public Long getId(){
    return id;
}

public void setId(Long id){
    this.id = id;
}

public void setName(String name){
    this.name = name;
}
public String getName(){
    return name;
}
public void setEmail(String email){
    this.email = email;
}
public String getEmail() {
    return email;
}

public void setDept(String dept){
    this.dept = dept;
}

public String getDept(){
    return dept;
}

}
