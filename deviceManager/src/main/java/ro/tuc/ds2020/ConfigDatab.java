package ro.tuc.ds2020;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ro.tuc.ds2020.entities.Device;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.repositories.DeviceRepository;
import ro.tuc.ds2020.repositories.UserRepository;

@Configuration
public class ConfigDatab {
    @Bean
    public CommandLineRunner initializeDeviceAndUserData(UserRepository userRepository, DeviceRepository deviceRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                // Initialize 10 User entities
                User user1 = new User(1);
                User user2 = new User(2);
                User user3 = new User(3);
                User user4 = new User(4);
                User user5 = new User(5);
                User user6 = new User(6);
                User user7 = new User(7);
                User user8 = new User(8);
                User user9 = new User(9);
                User user10 = new User(10);

                userRepository.save(user1);
                userRepository.save(user2);
                userRepository.save(user3);
                userRepository.save(user4);
                userRepository.save(user5);
                userRepository.save(user6);
                userRepository.save(user7);
                userRepository.save(user8);
                userRepository.save(user9);
                userRepository.save(user10);

                System.out.println("Initialized database with 10 users.");
            }

            if (deviceRepository.count() == 0) {
                // Retrieve users to set as references in Device entries
                User user1 = userRepository.findById(1).orElse(null);
                User user2 = userRepository.findById(2).orElse(null);
                User user3 = userRepository.findById(3).orElse(null);
                User user4 = userRepository.findById(4).orElse(null);
                User user5 = userRepository.findById(5).orElse(null);
                User user6 = userRepository.findById(6).orElse(null);
                User user7 = userRepository.findById(7).orElse(null);
                User user8 = userRepository.findById(8).orElse(null);
                User user9 = userRepository.findById(9).orElse(null);
                User user10 = userRepository.findById(10).orElse(null);

                // Initialize 10 Device entities linked to specific users
                deviceRepository.save(new Device(101, "Smart Thermostat", "123 Main St", 150, user1));
                deviceRepository.save(new Device(102, "Security Camera", "456 Oak Ave", 100, user2));
                deviceRepository.save(new Device(103, "Smart Light", "789 Pine Rd", 75, user3));
                deviceRepository.save(new Device(104, "Smart Plug", "321 Elm St", 50, user4));
                deviceRepository.save(new Device(105, "WiFi Router", "654 Maple Dr", 120, user5));
                deviceRepository.save(new Device(106, "Smart Speaker", "987 Cedar Ln", 90, user6));
                deviceRepository.save(new Device(107, "Air Purifier", "543 Birch Blvd", 110, user7));
                deviceRepository.save(new Device(108, "Water Heater", "678 Willow Way", 200, user8));
                deviceRepository.save(new Device(109, "Smart Lock", "159 Spruce Ct", 30, user9));
                deviceRepository.save(new Device(110, "Robot Vacuum", "246 Maple Ave", 60, user10));

                System.out.println("Initialized database with 10 devices linked to 10 users.");
            }
        };
    }

}
