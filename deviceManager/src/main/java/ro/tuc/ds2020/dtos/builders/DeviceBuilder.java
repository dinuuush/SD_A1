package ro.tuc.ds2020.dtos.builders;

import ro.tuc.ds2020.dtos.DeviceCreateDTO;
import ro.tuc.ds2020.dtos.DeviceDTO;
import ro.tuc.ds2020.entities.Device;
import ro.tuc.ds2020.entities.User;

public class DeviceBuilder {

    private DeviceBuilder() {
    }

    public static DeviceDTO toDeviceDTO(Device device) {
        return new DeviceDTO(
                device.getDescription(),
                device.getAddress(),
                device.getId_device(),
                device.getMaxHConsump(),
                device.getUser()
        );
    }

    public static Device toEntity(DeviceDTO deviceDTO) {
        return new Device(
                deviceDTO.getId_device(),
                deviceDTO.getDescription(),
                deviceDTO.getAddress(),
                deviceDTO.getMaxHourlyConsumption(),
                deviceDTO.getUser());
    }

    public static DeviceCreateDTO toDeviceCreateDTO(Device device) {
        return new DeviceCreateDTO(device.getDescription(), device.getAddress(), device.getMaxHConsump());
    }

    public static Device toEntity(DeviceCreateDTO deviceCreateDTO) {
        return new Device(deviceCreateDTO.getDescription(),deviceCreateDTO.getAddress(), deviceCreateDTO.getMaxHourlyConsumption());
    }
}
