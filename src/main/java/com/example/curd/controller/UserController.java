package com.example.curd.controller;

import java.util.*;

import com.example.curd.entity.UserEntity;

import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private Map<Long, UserEntity> userEntries = new HashMap<>();

    @GetMapping("/alluser")
    public List<UserEntity> getAllUser() {
        return new ArrayList<>(userEntries.values());
    }

    @PostMapping("/adduser")
    public String addUser(@RequestBody UserEntity body) {
        userEntries.put(body.getId(), body);
        return "Data added successfully";
    }
    @PutMapping("/edituser/{id}")
    public String editUser(@PathVariable Long id, @RequestBody UserEntity body){
        if(!userEntries.containsKey(id)){
            System.out.print("Id Not exsit");
            return "ID Not Found";
        }
        body.setId(id);
        userEntries.put(id, body);
        return "Data edit successfully";
    }
    @DeleteMapping("/deleteuser/{id}")
    public String deleteUser(@PathVariable Long id){
        if(!userEntries.containsKey(id)){
            System.out.print("Id Not exsit");
            return "ID Not Found";
        }
        userEntries.remove(id);
       
        return "User deleted successfully";
    }
}
