package ro.tuc.ds2020.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import ro.tuc.ds2020.dtos.UserDTO;
import ro.tuc.ds2020.services.UserService;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@CrossOrigin
public class UserController {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;
    RestTemplate restTemplate;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
        this.restTemplate = new RestTemplate();
    }

    @GetMapping("admin/user/getUsers")
    public List<UserDTO> getUsers() {
        List<UserDTO> userDTOs = userService.findUser();
        return userDTOs;
    }

    @GetMapping("admin/user/getUser/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable("id") Integer userId) {
        UserDTO dto = userService.findUserById(userId);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @PutMapping("admin/user/updateUser/{userId}")
    public ResponseEntity<String> updateUser(@PathVariable Integer userId, @RequestBody UserDTO userDTO) {
        try {
            userService.update(userId, userDTO);
        } catch (ResourceNotFoundException e) {
            LOGGER.error("User with ID {} not found, cannot update.", userId);
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("User updated successfully.", HttpStatus.NO_CONTENT);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserDTO userDTO) {
        String loginResult = userService.login(userDTO);
        if ("invalid credentials".equals(loginResult)) {
            return new ResponseEntity<>("Invalid credentials", HttpStatus.NOT_FOUND);
        }
        Map<String, Object> response = new HashMap<>();
        response.put("userRole", loginResult);
        response.put("userId", userDTO.getId_user());
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @DeleteMapping("admin/user/deleteUser/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer userId) {
        try {
            userService.delete(userId);
        } catch (ResourceNotFoundException e) {
            LOGGER.error("User with ID {} not found, cannot delete.", userId);
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }

        ////////////////////////////
        String deviceManagerUrl = "http://localhost:8081/deleteuser";
        String deleteUrl = deviceManagerUrl + "/" + userId;
        try {
            restTemplate.delete(deleteUrl);
        } catch (Exception e) {
            LOGGER.error("Failed to notify deviceManager to delete user ID {}: {}", userId, e.getMessage());
            return new ResponseEntity<>("User deleted, but failed to notify device manager.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>("User deleted and device manager notified successfully.", HttpStatus.NO_CONTENT);
    }


    @PostMapping("admin/user/addUser")
    public ResponseEntity<String> addUser(@RequestBody UserDTO userDTO) {
        Integer clientId = userService.insert(userDTO);
        //////////////////////////////////////
        String deviceManagerUrl = "hhttp://localhost:8081/adduser";
        String updateUrl = deviceManagerUrl + "/" + clientId;
        try {
            restTemplate.postForObject(updateUrl, clientId, Integer.class);
        } catch (Exception e) {
            LOGGER.error("Failed to send client ID {} to deviceManager: {}", clientId, e.getMessage());
            return new ResponseEntity<>("Failed to create client and notify device manager.", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<>("Client created and device manager notified successfully.", HttpStatus.CREATED);
    }

}
