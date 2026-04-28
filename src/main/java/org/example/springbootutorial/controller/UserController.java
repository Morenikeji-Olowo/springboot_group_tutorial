package org.example.springbootutorial.controller;

import org.example.springbootutorial.models.User;
import org.example.springbootutorial.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String getLoginPage(){
        return "login";
    }

    @GetMapping("/register")
    public String getRegisterPage(@ModelAttribute User user, Model model){
        model.addAttribute("user",user);
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Param("username") String username, @Param("password") String password){

        return "register";
    }
}
