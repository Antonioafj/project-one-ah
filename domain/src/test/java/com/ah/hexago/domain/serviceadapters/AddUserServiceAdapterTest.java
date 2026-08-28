package com.ah.hexago.domain.serviceadapters;


import com.ah.hexago.domain.models.User;
import com.ah.hexago.domain.ports.NameVerifierService;
import com.ah.hexago.domain.ports.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AddUserServiceAdapterTest {

    @Mock
    private NameVerifierService nameVerifierService;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AddUserServiceAdapter addUserServiceAdapter;


    @Test
    public void giveAUser_itCallsTheNameVerifier() {
        String nameOfUser = "A Name";
        User newUser = User.builder().name(nameOfUser).build();

        when(nameVerifierService.verifyName(nameOfUser)).thenReturn(true);

        addUserServiceAdapter.addUser(newUser);

        verify(nameVerifierService).verifyName(nameOfUser);
    }

    @Test
    public void givenAUserWithAnInvalidName_itDoesNotCallTheUserRepository() {
        String nameOfUser = "bad 777 name";
        User newUser = User.builder().name(nameOfUser).build();

        when(nameVerifierService.verifyName(nameOfUser)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> {

            addUserServiceAdapter.addUser(newUser);
        });

        verify(nameVerifierService).verifyName(nameOfUser);
        verify(userRepository, never()).addUser(newUser);

    }

    @Test
    public void givenAUserWithAnInvalidName_itReturnsANegativeUserId() {
        String nameOfUser = "bad 777 name";
        User newUser = User.builder().name(nameOfUser).build();

        when(nameVerifierService.verifyName(nameOfUser)).thenReturn(false);

       RuntimeException exception =  assertThrows(RuntimeException.class, () -> {
           addUserServiceAdapter.addUser(newUser);
        });

       assertEquals("Nome de usuário inválido " + nameOfUser, exception.getMessage());

        verify(nameVerifierService).verifyName(nameOfUser);
        verify(userRepository, never()).addUser(newUser);
    }

    @Test
    public void givenAValidUser_itCallsTheUserRepository() {
        String nameOfUser = "A name";
        User newUser = User.builder().name(nameOfUser).build();

        when(nameVerifierService.verifyName(nameOfUser)).thenReturn(true);
        when(userRepository.addUser(newUser)).thenReturn(1);

        addUserServiceAdapter.addUser(newUser);

        verify(userRepository).addUser(newUser);

    }

    @Test
    public void givenAValidUser_itReturnsTheUserId() {
        int userId = 1;

        String nameOfUser = "A name";
        User newUser = User.builder().name(nameOfUser).build();

        when(nameVerifierService.verifyName(nameOfUser)).thenReturn(true);
        when(userRepository.addUser(newUser)).thenReturn(userId);

        assertTrue(addUserServiceAdapter.addUser(newUser) == userId);

        verify(userRepository).addUser(newUser);
    }


    @Test
    public void givenAUserWithAnEmptyName_itDoesNotSaveTheUserToTheRepository() {

        User newUser = User.builder().name("").build();

        assertThrows(IllegalArgumentException.class, () -> {

         addUserServiceAdapter.addUser(newUser);
     });

        verify(userRepository, never()).addUser(newUser);

    }

    @Test
    public void givenAUserWhithAnEmptyName_itReturbsANegativeUserId() {
        User newUser = User.builder().name("").build();

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {

            addUserServiceAdapter.addUser(newUser);

        });

        assertEquals("Digite o nome do usuario", exception.getMessage());

        verify(userRepository, never()).addUser(newUser);
    }

}










