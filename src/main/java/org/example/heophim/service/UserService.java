package org.example.heophim.service;

public interface UserService {
    void register(String email, String password);
    void login(String email, String password);
}
