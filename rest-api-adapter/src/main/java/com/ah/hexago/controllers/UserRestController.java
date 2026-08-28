package com.ah.hexago.controllers;

import com.ah.hexago.domain.models.User;
import com.ah.hexago.domain.ports.AddUserService;
import com.ah.hexago.domain.ports.GetUserService;
import com.ah.hexago.models.ErrorMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserRestController {

    private GetUserService getUserService;

    private AddUserService addUserService;

    @Autowired
    public UserRestController(GetUserService getUserService, AddUserService addUserService) {
        this.getUserService = getUserService;
        this.addUserService = addUserService;
    }

    @GetMapping
    public List<User> getUsers() {
        return getUserService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUser(@PathVariable int userId){
        Optional<User> possibleUser = getUserService.getUser(userId);
        if (possibleUser.isPresent()){
            return new ResponseEntity(possibleUser.get(), HttpStatus.OK);
        }

        return new ResponseEntity(
                ErrorMessage.builder().message("User with id " + userId + " was not found").build(),
                HttpStatus.NOT_FOUND
        );
    }

    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody User newUser) {
        int userId = addUserService.addUser(newUser);
        if (userId > 0) {
            return new ResponseEntity("{\"id\":"  + userId + "}", HttpStatus.CREATED);
        }
        return new ResponseEntity(HttpStatus.BAD_REQUEST);
    }
}
