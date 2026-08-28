package com.ah.hexago.configuration;


import com.ah.hexago.domain.ports.AddUserService;
import com.ah.hexago.domain.ports.GetUserService;
import com.ah.hexago.domain.ports.NameVerifierService;
import com.ah.hexago.domain.ports.UserRepository;
import com.ah.hexago.domain.serviceadapters.AddUserServiceAdapter;
import com.ah.hexago.domain.serviceadapters.GetUserServiceAdapter;
import com.ah.hexago.repositoryadapters.UserRepositoryAdapter;
import com.ah.hexago.verifiers.NameVerifierAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfiguration {

    @Bean
    public AddUserService addUserService(NameVerifierService nameVerifierService, UserRepository userRepository){
        return new AddUserServiceAdapter(nameVerifierService, userRepository);
    }

    @Bean
    public GetUserService getUserService(UserRepository userRepository){
        return new GetUserServiceAdapter(userRepository);
    }


    @Bean
    public NameVerifierService nameVerifierService() {
        return new NameVerifierAdapter();
    }

    @Bean
    public UserRepository userRepository() {
        return new UserRepositoryAdapter();
    }


}
