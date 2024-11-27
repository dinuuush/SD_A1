package ro.tuc.ds2020.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.services.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
public class UserController {

    private final UserService userService;
    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/admin/devices/insertUser/{userId}")
    public ResponseEntity<String> insertUser(@PathVariable Integer userId) {
        try {
            LOGGER.info("Received request to insert user with ID: {}", userId);
            User user = new User(userId);
            userService.addUser(user);
            return new ResponseEntity<>("User with ID " + userId + " inserted successfully.", HttpStatus.CREATED);
        } catch (Exception e) {
            LOGGER.error("Error inserting user with ID: {}", userId, e);
            return new ResponseEntity<>("Error inserting user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/admin/devices/deleteUser/{userId}")
    public ResponseEntity<String> deleteUserById(@PathVariable Integer userId) {
        Integer response =  userService.deleteUser(userId);
        if(response == 1) {
            return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
    }

}
