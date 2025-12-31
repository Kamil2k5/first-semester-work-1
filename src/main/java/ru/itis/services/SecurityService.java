package ru.itis.services;

import ru.itis.models.User;

public interface SecurityService {
    String registerUser(String email, String username, String password, String passwordRepeat);
    String loginUser(String email, String password);
    User getUser(String sessionId);
}