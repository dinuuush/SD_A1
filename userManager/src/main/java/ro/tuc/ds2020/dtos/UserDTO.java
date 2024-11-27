package ro.tuc.ds2020.dtos;

import org.springframework.hateoas.RepresentationModel;
import ro.tuc.ds2020.entities.UserRole;

import java.util.Objects;

public class UserDTO extends RepresentationModel<UserDTO> { // for update get and delete
    private Integer id_user;
    private String name;
    private UserRole role;
    private String password;

    public UserDTO() {
    }

    public UserDTO(Integer id_user, String name, UserRole role, String password) {
        this.id_user = id_user;
        this.name = name;
        this.role = role;
        this.password = password;
    }

    public Integer getId_user() {
        return id_user;
    }

    public void setId_user(Integer id_user) {
        this.id_user = id_user;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserDTO userDTO = (UserDTO) o;
        return name == userDTO.name &&
                Objects.equals(role, userDTO.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, role, password);
    }
}
