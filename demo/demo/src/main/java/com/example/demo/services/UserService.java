package com.example.demo.services;

public interface UserService {
    String signup(String username, String password);
    String login(String username, String password);
}
