package ro.tuc.ds2020.dtos;

import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.UserRole;

public class UserCreateDTO extends RepresentationModel<UserCreateDTO> {  // for user creation without id
    private String name;
    private UserRole role;
    private String password;

    public UserCreateDTO() {}

    public UserCreateDTO(String name, UserRole role, String password) {
        this.name = name;
        this.role = role;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
