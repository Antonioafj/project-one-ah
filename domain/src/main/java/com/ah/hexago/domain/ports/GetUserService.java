package com.ah.hexago.domain.ports;

import com.ah.hexago.domain.models.User;

import java.util.List;
import java.util.Optional;

public interface GetUserService {

    List<User> getAllUsers();

    Optional<User> getUser(int userId);

}
