package ro.tuc.ds2020;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.entities.UserRole;
import ro.tuc.ds2020.repositories.UserRepository;

@Configuration
public class ConfigDatab {
    @Bean
    public CommandLineRunner initializeData(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                userRepository.save(new User(1, "Alice", UserRole.ADMIN, "password123"));
                userRepository.save(new User(2, "Bob", UserRole.CLIENT, "password123"));
                userRepository.save(new User(3, "Charlie", UserRole.CLIENT, "password123"));
                userRepository.save(new User(4, "David", UserRole.CLIENT, "password123"));
                userRepository.save(new User(5, "Eve", UserRole.CLIENT, "password123"));
                userRepository.save(new User(6, "Frank", UserRole.ADMIN, "password123"));
                userRepository.save(new User(7, "Grace", UserRole.CLIENT, "password123"));
                userRepository.save(new User(8, "Hank", UserRole.CLIENT, "password123"));
                userRepository.save(new User(9, "Ivy", UserRole.CLIENT, "password123"));
                userRepository.save(new User(10, "Jack", UserRole.ADMIN, "password123"));

                System.out.println("Initialized database with 10 users.");
            }
        };
    }
}
