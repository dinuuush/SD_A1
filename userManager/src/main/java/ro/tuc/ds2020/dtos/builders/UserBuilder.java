package ro.tuc.ds2020.dtos.builders;

import ro.tuc.ds2020.dtos.LoginDTO;
import ro.tuc.ds2020.dtos.UserCreateDTO;
import ro.tuc.ds2020.dtos.UserDTO;
import ro.tuc.ds2020.entities.User;

public class UserBuilder {

    private UserBuilder() {
    }

    public static UserDTO toUserDTO(User user) {
        return new UserDTO(user.getId(), user.getName(), user.getRole(), user.getPassword());
    }

    public static User toEntity(UserDTO userDTO) {
        return new User(userDTO.getId_user(), userDTO.getName(), userDTO.getRole(), userDTO.getPassword());
    }

    public static User toEntity(UserCreateDTO userCreateDTO) {
        return new User(null, userCreateDTO.getName(), userCreateDTO.getRole(), userCreateDTO.getPassword());
    }

    public static UserCreateDTO toUserCreateDTO(User user) {
        return new UserCreateDTO(user.getName(), user.getRole(), user.getPassword());
    }

    public static User toEntity(LoginDTO loginDTO) {
        return new User(loginDTO.getName(), loginDTO.getPassword());
    }

    public static LoginDTO toLoginDTO(User user) {
        return new LoginDTO(user.getName(), user.getPassword());
    }
}
