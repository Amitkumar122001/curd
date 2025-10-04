package com.example.curd.entity;

public class UserEntity {

    private Long id;
    private String name;
    private String email;

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id= id;
    }
    public String getName(){
        return name;
    };
    public String getEmail(){
        return email;
    }

}
