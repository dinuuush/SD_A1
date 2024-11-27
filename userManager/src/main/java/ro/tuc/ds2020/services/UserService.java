package ro.tuc.ds2020.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.LoginDTO;
import ro.tuc.ds2020.dtos.UserCreateDTO;
import ro.tuc.ds2020.dtos.UserDTO;
import ro.tuc.ds2020.dtos.builders.UserBuilder;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.repositories.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDTO> findUser() {
        List<User> userList = userRepository.findAll();
        return userList.stream()
                .map(UserBuilder::toUserDTO)
                .collect(Collectors.toList());
    }

    public boolean existsById(Integer userId) {
        return userRepository.existsById(userId);
    }


    public UserDTO findUserById(Integer id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (!userOptional.isPresent()) {
            LOGGER.error("User with id {} was not found in db", id);
            throw new ResourceNotFoundException(User.class.getSimpleName() + " with id: " + id);
        }
        return UserBuilder.toUserDTO(userOptional.get());
    }

    public Integer insert(UserCreateDTO userCreateDTO) {
        User user = UserBuilder.toEntity(userCreateDTO);
        user = userRepository.save(user);
        LOGGER.debug("User with id {} was inserted in db", user.getId());
        return user.getId();
    }

    public void update(Integer userId, UserDTO userDTO) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(User.class.getSimpleName() + " with id: " + userId));
        existingUser.setName(userDTO.getName());
        existingUser.setRole(userDTO.getRole());
        existingUser.setId(userDTO.getId_user());
        existingUser.setPassword(userDTO.getPassword());
        userRepository.save(existingUser);
        LOGGER.debug("User with id {} was updated in db", userId);
    }

    public void delete(Integer userId) {
        if (!userRepository.existsById(userId)) {
            LOGGER.error("User with id {} was not found in db", userId);
            throw new ResourceNotFoundException(User.class.getSimpleName() + " with id: " + userId);
        }
        userRepository.deleteById(userId);
        LOGGER.debug("User with id {} was deleted from db", userId);
    }

    public List<UserDTO> getAllUsers() {
        List<User> userList = userRepository.findAll();
        List<UserDTO> userDTOList = new ArrayList<>();
        for (User user : userList) {
            UserDTO userDTO = new UserDTO(user.getId(), user.getName(), user.getRole(), user.getPassword());
            userDTOList.add(userDTO);
        }

        return userDTOList;
    }
    public String login(LoginDTO loginDTO) {
        String name = loginDTO.getName();
        String password = loginDTO.getPassword();
        User userLogIn = userRepository.findUserByName(name);
        if (userLogIn == null) {
            return "invalid credentials";
        }
        if (!userLogIn.getPassword().equals(password)) {
            return "invalid credentials";
        }
        return userLogIn.getId() + ":" + userLogIn.getRole().toString();
    }
}
