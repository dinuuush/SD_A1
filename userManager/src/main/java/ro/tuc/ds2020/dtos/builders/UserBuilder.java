package ro.tuc.ds2020.dtos.builders;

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
}
