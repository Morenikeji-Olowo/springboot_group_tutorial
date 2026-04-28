package org.example.springbootutorial.service;

import org.example.springbootutorial.models.User;
import org.example.springbootutorial.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void registerUser(User user){
        if(userRepository.getUserByEmail(user.getEmail()) != null){
            throw new RuntimeException("User already exists");
        }
       userRepository.save(user);
    }

    public User loginUser(@RequestParam String email, @RequestParam String password){
        User user = userRepository.getUserByEmail(email);
        if (password  != user.getPassword()){
            throw new RuntimeException("Incorrect password");
        }
        return user;
    }


}
