package com.hyperskill.demo.Mapper;

import com.hyperskill.demo.DTO.UserDTO;
import com.hyperskill.demo.entity.User;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


@Component
public class Mapper {


    public UserDTO convertUserToDTO(User user){
        return new UserDTO(user.getId(), user.getFullname(), user.getEmail());
    }

    public User convertDTOToUser(UserDTO dto){
        User user = new User(dto.getName(), dto.getEmail(),null);
        user.setAccountCreatedAt(LocalDate.now());
        return user;
    }
}
