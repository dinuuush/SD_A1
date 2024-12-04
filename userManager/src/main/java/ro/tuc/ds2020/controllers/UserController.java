package ro.tuc.ds2020.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.hateoas.Link;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import ro.tuc.ds2020.dtos.LoginDTO;
import ro.tuc.ds2020.dtos.UserCreateDTO;
import ro.tuc.ds2020.dtos.UserDTO;
import ro.tuc.ds2020.dtos.builders.UserBuilder;
import ro.tuc.ds2020.entities.User;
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
    @Value("${SPRING_DEVICE_API:localhost}")
    private String deviceURL;

    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("admin/user/getUsers")
    public ResponseEntity<List<UserDTO>> getUsers() {
        List<UserDTO> userDTOs = userService.findUser();
        return new ResponseEntity<>(userDTOs, HttpStatus.OK);
    }

    @GetMapping("admin/user/getUser/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable("id") Integer userId) {
        UserDTO dto = userService.findUserById(userId);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @PutMapping("admin/user/updateUser/{userId}")
    public ResponseEntity<String> updateUser(@PathVariable Integer userId, @RequestBody UserCreateDTO userCreateDTO) {
        try {
            userService.update(userId, userCreateDTO);
        } catch (ResourceNotFoundException e) {
            LOGGER.error("User with ID {} not found, cannot update.", userId);
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("User updated successfully.", HttpStatus.NO_CONTENT);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginDTO loginDTO) {
        String loginResult = userService.login(loginDTO);
        if ("invalid credentials".equals(loginResult)) {
            return new ResponseEntity<>("Invalid credentials", HttpStatus.NOT_FOUND);
        }
        System.out.println(loginResult);
        return new ResponseEntity<>(loginResult, HttpStatus.OK);
    }

    @DeleteMapping("admin/user/deleteUser/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer userId) {
        if (!userService.existsById(userId)) {
            LOGGER.error("User with ID {} not found, cannot delete.", userId);
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
        }
        String deviceManagerUrl = deviceURL + "admin/devices/deleteUser/" + userId;

        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> requestEntity = new HttpEntity<>(headers);
            ResponseEntity<String> response = restTemplate.exchange(
                    deviceManagerUrl,
                    HttpMethod.DELETE,
                    requestEntity,
                    String.class
            );
        } catch (Exception e) {
            LOGGER.error("Failed to notify deviceManager to delete user ID {}: {}", userId, e.getMessage());
            return new ResponseEntity<>("Failed to notify device manager.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        try {
            userService.delete(userId);
            LOGGER.info("User with ID {} deleted successfully from the local database.", userId);
            return new ResponseEntity<>("User deleted and device manager notified successfully.", HttpStatus.NO_CONTENT);
        } catch (ResourceNotFoundException e) {
            LOGGER.error("User with ID {} not found in database during deletion process.", userId);
            return new ResponseEntity<>("User not found during deletion.", HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            LOGGER.error("Failed to delete user with ID {}: {}", userId, e.getMessage());
            return new ResponseEntity<>("Failed to delete user.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PostMapping("admin/user/addUser")
    public ResponseEntity<String> addUser(@RequestBody UserCreateDTO userCreateDTO) {
        Integer clientId = userService.insert(userCreateDTO);
        User user = UserBuilder.toEntity(userCreateDTO);
        user.setId(clientId);



        String deviceManagerUrl = deviceURL +  "admin/devices/insertUser/" + clientId;

        try {
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<String> requestEntity = new HttpEntity<>(headers);
            ResponseEntity<String> response = restTemplate.exchange(
                    deviceManagerUrl,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

        } catch (Exception e) {
            LOGGER.error("Failed to send client ID {} to deviceManager: {}", clientId, e.getMessage());
            return new ResponseEntity<>("Failed to notify device manager.", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<>("Client created and device manager notified successfully.", HttpStatus.CREATED);
    }


}
