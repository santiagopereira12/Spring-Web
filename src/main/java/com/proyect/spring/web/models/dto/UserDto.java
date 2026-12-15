package com.proyect.spring.web.models.dto;

import com.proyect.spring.web.models.User;

public class UserDto {

    private String Title;
    private User user;

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
