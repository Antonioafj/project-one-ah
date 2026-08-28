package com.ah.hexago.domain.serviceadapters;

import com.ah.hexago.domain.models.User;
import com.ah.hexago.domain.ports.GetUserService;
import com.ah.hexago.domain.ports.UserRepository;

import java.util.List;
import java.util.Optional;

public class GetUserServiceAdapter implements GetUserService {

    private UserRepository userRepository;

    public GetUserServiceAdapter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAllUsers() {

        List<User> buscarUser = userRepository.getUsers();

        return buscarUser;
    }

    @Override
    public Optional<User> getUser(int userId) {

        Optional<User> buscaPorId = userRepository.getUser(userId);

        return buscaPorId;
    }
}
