package com.proyect.spring.web.controllers;

import com.proyect.spring.web.models.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class RestUserController {
    User user = new User("Santiago", "Pereira");
    Map<String, Object> body = new HashMap<>();

    @GetMapping("/detailsRest")
    public Map<String, Object> details(){
        body.put("title", "Hola Mundo with Spring Boot");
        body.put("User",user);
        return body;
    }
}
