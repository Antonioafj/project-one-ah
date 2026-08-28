package com.ah.hexago.domain.serviceadapters;

import com.ah.hexago.domain.models.User;
import com.ah.hexago.domain.ports.AddUserService;
import com.ah.hexago.domain.ports.NameVerifierService;
import com.ah.hexago.domain.ports.UserRepository;

public class AddUserServiceAdapter implements AddUserService {

    private NameVerifierService nameVerifierService;

    private UserRepository userRepository;

    public AddUserServiceAdapter(NameVerifierService nameVerifierService, UserRepository userRepository) {
        this.nameVerifierService = nameVerifierService;
        this.userRepository = userRepository;
    }

    @Override
    public int addUser(User newUser) {

        if (newUser == null || newUser.getName() == null || newUser.getName().isBlank()){
            throw new IllegalArgumentException("Digite o nome do usuario" );
        }

        boolean isNameValid = nameVerifierService.verifyName(newUser.getName());


            if (!isNameValid){
                throw new RuntimeException("Nome de usuário inválido " + newUser.getName());

        }

        return userRepository.addUser(newUser);
    }
}
