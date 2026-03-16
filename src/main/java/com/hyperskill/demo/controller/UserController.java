package com.hyperskill.demo.controller;


import com.hyperskill.demo.DTO.UserDTO;
import com.hyperskill.demo.entity.User;
import com.hyperskill.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {


    private final UserService service;

    @Autowired
    UserController(UserService service){
        this.service = service;
    }

    @GetMapping("/user")
    public List<UserDTO> returnAll(){
        return service.getAllUser();
    }


    @PostMapping("/user")
    public ResponseEntity<String> saveUser(@RequestBody User user){
        service.save(new  User(user.getFullname(), user.getEmail(), user.getAccountCreatedAt()));
        return ResponseEntity.ok(String.format("Created user %s", user.getFullname()));
    }
}
