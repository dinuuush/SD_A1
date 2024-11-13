package ro.tuc.ds2020.dtos;

import org.springframework.hateoas.RepresentationModel;

import java.util.UUID;

public class DeviceDTO extends RepresentationModel<DeviceDTO>  {
    private Integer id_device;
    private String description;
    private String address;
    private Integer maxHourlyConsumption;
    private Integer id_user;

    public DeviceDTO() {
    }

    public DeviceDTO(String description, String address, Integer id_device, Integer maxHourlyConsumption, Integer id_user) {
        this.description = description;
        this.address = address;
        this.id_device = id_device;
        this.maxHourlyConsumption = maxHourlyConsumption;
        this.id_user = id_user;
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

    public Integer getMaxHourlyConsumption() {
        return maxHourlyConsumption;
    }

    public void setMaxHourlyConsumption(Integer maxHourlyConsumption) {
        this.maxHourlyConsumption = maxHourlyConsumption;
    }

    public Integer getId_user() {
        return id_user;
    }

    public void setId_user(Integer id_user) {
        this.id_user = id_user;
    }
}
