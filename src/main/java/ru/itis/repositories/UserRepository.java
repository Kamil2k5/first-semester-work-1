package ru.itis.repositories;

import ru.itis.models.User;

public interface UserRepository {
    Long createUser(User user);
    User getUserByLogin(String login);
    User getUserById(Long id);
}