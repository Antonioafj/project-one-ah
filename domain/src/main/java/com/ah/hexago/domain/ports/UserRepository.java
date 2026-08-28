package com.ah.hexago.domain.ports;

import com.ah.hexago.domain.models.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    int addUser(User newUser);

    List<User> getUsers();

    void deleteUser(int id);

    Optional<User> getUser(int userId);
}
