package ro.tuc.ds2020.services;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.repositories.UserRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final DeviceService deviceService;

    public UserService(UserRepository userRepository, DeviceService deviceService) {
        this.userRepository = userRepository;
        this.deviceService = deviceService;
    }

    public Integer deleteUser(Integer userId) {
        if (userRepository.existsById(userId)) {
            deviceService.deleteAllDevicesByUserId(userId);
            userRepository.deleteById(userId);
            return 1;
        }
        return 0;
    }


    public User addUser(User user) {
        return userRepository.save(user);
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
}
