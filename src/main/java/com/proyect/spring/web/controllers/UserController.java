package com.proyect.spring.web.controllers;

import com.proyect.spring.web.models.User;
import com.proyect.spring.web.models.dto.UserDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/app/spring")
public class UserController {

    @GetMapping("/details-dto")
    @ResponseBody
    public UserDto detailsDto(){
        UserDto userDto = new UserDto();
        User user = new User("Santiago","Pereira");
        userDto.setUser(user);
        userDto.setTitle("Hola Mundo, Spring Boot, con DTO");
        return userDto;
    }

    @GetMapping("/details")
    public String details(Model model){
        User user = new User("Santiago", "Pereira");
        model.addAttribute("title", "Hola Mundo with Spring Boot");
        model.addAttribute("user",user);
        return "details";
    }
}
