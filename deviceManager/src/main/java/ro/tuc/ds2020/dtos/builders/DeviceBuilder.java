package ro.tuc.ds2020.dtos.builders;

import ro.tuc.ds2020.dtos.DeviceDTO;
import ro.tuc.ds2020.entities.Device;
import ro.tuc.ds2020.entities.User;

public class DeviceBuilder {

    private DeviceBuilder() {
    }

    public static DeviceDTO toDeviceDTO(Device device) {
        Integer userId = device.getUser() != null ? device.getUser().getId_user() : null;

        return new DeviceDTO(
                device.getDescription(),
                device.getAddress(),
                device.getId_device(),
                device.getMaxHConsump(),
                userId
        );
    }

    public static Device toEntity(DeviceDTO deviceDTO) {
        User user = new User();
        if (deviceDTO.getId_user() != null) {
            user.setId_user(deviceDTO.getId_user());
        }
        return new Device(
                deviceDTO.getId_device(),
                deviceDTO.getDescription(),
                deviceDTO.getAddress(),
                deviceDTO.getMaxHourlyConsumption(),
                user
        );
    }
}
