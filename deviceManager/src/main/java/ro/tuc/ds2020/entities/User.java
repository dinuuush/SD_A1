package ro.tuc.ds2020.entities;

import javax.persistence.*;
import javax.persistence.Entity;
import java.io.Serializable;

@Entity(name = "myClient")
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="id_user", nullable=false)
    private Integer id_user;

    public User(){

    }

    public User(Integer id_user) {
        this.id_user = id_user;
    }

    public Integer getId_user() {
        return id_user;
    }

    public void setId_user(Integer id_user) {
        this.id_user = id_user;
    }
}
