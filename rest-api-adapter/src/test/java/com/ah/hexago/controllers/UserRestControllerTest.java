package com.ah.hexago.controllers;

import com.ah.hexago.domain.models.User;
import com.ah.hexago.domain.ports.AddUserService;
import com.ah.hexago.domain.ports.GetUserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserRestControllerTest {

    @Mock
    private GetUserService getUserServiceMock;

    @Mock
    private AddUserService addUserServiceMock;

    @InjectMocks
    private UserRestController userRestController;

    @Test
    public void getAllUsers_callsTheGetUserService() {
        when(getUserServiceMock.getAllUsers()).thenReturn(Collections.emptyList());

        userRestController.getUsers();

        verify(getUserServiceMock).getAllUsers();
    }

    @Test
    public void getUser_callsTheGetUserService() {
        int userId = 123;

        when(getUserServiceMock.getUser(userId)).thenReturn(Optional.empty());

        userRestController.getUser(userId);

        verify(getUserServiceMock).getUser(userId);
    }

    @Test
    public void getUser_givenAUserThatExists_returnsThatUser() {
        int userId = 123;
        User userToRetrieve = User.builder().id(userId).name("User name").build();

        when(getUserServiceMock.getUser(userId)).thenReturn(Optional.of(userToRetrieve));

        ResponseEntity responseEntity = userRestController.getUser(userId);
        User returnedUser = ((User)responseEntity.getBody());

        assertTrue(responseEntity.getStatusCode() == HttpStatus.OK);
        assertTrue(returnedUser.equals(userToRetrieve));

        verify(getUserServiceMock).getUser(userId);
    }

    @Test
    public void getUser_givenAUserThatDoesNotExist_returnsABadRequest() {
        int userId = 123;

        when(getUserServiceMock.getUser(userId)).thenReturn(Optional.empty());

        ResponseEntity responseEntity = userRestController.getUser(userId);

        assertTrue(responseEntity.getStatusCode() == HttpStatus.NOT_FOUND);

        verify(getUserServiceMock).getUser(userId);
    }

    @Test
    public void getUser_givenAUserThatDoesNotExist_returnsErrorMessage() {
        int userId = 123;

        when(getUserServiceMock.getUser(userId)).thenReturn(Optional.empty());

        ResponseEntity responseEntity = userRestController.getUser(userId);

        assertTrue(responseEntity.getBody().toString().contains("User with id " + userId + " was not found"));

        verify(getUserServiceMock).getUser(userId);
    }

    @Test
    public void addUser_callsTheAddUserService() {
        User newUser = User.builder().name("Name").build();

        when(addUserServiceMock.addUser(newUser)).thenReturn(1);

        userRestController.addUser(newUser);

        verify(addUserServiceMock).addUser(newUser);
    }

    @Test
    public void addUser_givenAValidUserThatIsSaved_returnsACreateResponseWithTheUserId() {
        User newUser = User.builder().name("Name").build();

        when(addUserServiceMock.addUser(newUser)).thenReturn(1);

        ResponseEntity responseEntity = userRestController.addUser(newUser);

        assertEquals(HttpStatus.CREATED, responseEntity.getStatusCode());
        assertEquals("{\"id\":1}", responseEntity.getBody().toString());

        verify(addUserServiceMock).addUser(newUser);
    }

    @Test
    public void addUser_givenAUserThatIsNoSaved_returnsABadRequestResponse() {
        User newUser = User.builder().name("").build();

        when(addUserServiceMock.addUser(newUser)).thenReturn(-1);

        ResponseEntity responseEntity = userRestController.addUser(newUser);

        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());

        verify(addUserServiceMock).addUser(newUser);
    }
}














