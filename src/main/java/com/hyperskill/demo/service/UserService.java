package com.hyperskill.demo.service;


import com.hyperskill.demo.DTO.UserDTO;
import com.hyperskill.demo.Mapper.Mapper;
import com.hyperskill.demo.entity.User;
import com.hyperskill.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class UserService {

   private final UserRepository repository;
   private final Mapper mapper;


    @Autowired
    UserService(UserRepository repository, Mapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    public User save(User toSave){
        return repository.save(toSave);
    }


    public User findbyId(int id){
        Long idToFind = (long) id;
        Optional<User> toFind = repository.findById(idToFind);

        if(toFind.isEmpty()){
            System.out.println("Not Found");
        }

        return toFind.get();
    }

    public List<UserDTO> getAllUser(){
        return StreamSupport.stream(repository.findAll().spliterator(),false)
                .map(mapper::convertUserToDTO)
                .collect(Collectors.toList());
    }

    public Iterable<User> findAllUser(){
        return repository.findAll();
    }
}
