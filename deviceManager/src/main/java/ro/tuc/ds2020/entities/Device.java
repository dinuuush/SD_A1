package ro.tuc.ds2020.entities;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;

import ro.tuc.ds2020.entities.Device;

import javax.persistence.*;
import javax.persistence.Entity;
import java.io.Serializable;

@Entity(name = "myDevice")
public class Device implements Serializable {

    @Id
    @Column(name = "id_device", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_device;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "address", nullable = false)
    private String address;

    @Column(name = "maxHConsump", nullable = false)
    private Integer maxHConsump;

    @ManyToOne(optional = true)
    @JoinColumn(name = "id_user", referencedColumnName = "id_user", nullable = true)
    private User user;


    public Device() {
    }

    public Device(Integer id_device, String description, String address, Integer maxHConsump, User user) {
        this.id_device = id_device;
        this.description = description;
        this.address = address;
        this.maxHConsump = maxHConsump;
        this.user = user;
    }

    public Device(String description, String address, Integer maxHConsump, User user) {
        this.description = description;
        this.address = address;
        this.maxHConsump = maxHConsump;
        this.user = user;
    }

    public Device(String description, String address, Integer maxHConsump) {
        this.description = description;
        this.address = address;
        this.maxHConsump = maxHConsump;
    }



    public Integer getId_device() {
        return id_device;
    }

    public void setId_device(Integer id_device) {
        this.id_device = id_device;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getMaxHConsump() {
        return maxHConsump;
    }

    public void setMaxHConsump(Integer maxHConsump) {
        this.maxHConsump = maxHConsump;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
