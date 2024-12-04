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
                userRepository.save(new User(1, "Popescu Ion", UserRole.ADMIN, "parola"));
                userRepository.save(new User(2, "Ionescu Maria", UserRole.CLIENT, "parola"));
                userRepository.save(new User(3, "Georgescu Mihai", UserRole.CLIENT, "parola"));
                userRepository.save(new User(4, "Vasilescu Elena", UserRole.CLIENT, "parola"));
                userRepository.save(new User(5, "Dumitru Andrei", UserRole.CLIENT, "parola"));
                userRepository.save(new User(6, "Stoica Ioana", UserRole.ADMIN, "parola"));
                userRepository.save(new User(7, "Popa Adrian", UserRole.CLIENT, "parola"));
                userRepository.save(new User(8, "Tudor Anca", UserRole.CLIENT, "parola"));
                userRepository.save(new User(9, "Marin Florin", UserRole.CLIENT, "parola"));
                userRepository.save(new User(10, "Radu Cristina", UserRole.ADMIN, "parola"));

                System.out.println("Initialized database with 10 users.");
            }
        };
    }
}
