package ro.tuc.ds2020.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import ro.tuc.ds2020.dtos.DeviceCreateDTO;
import ro.tuc.ds2020.dtos.DeviceDTO;
import ro.tuc.ds2020.dtos.builders.DeviceBuilder;
import ro.tuc.ds2020.entities.Device;
import ro.tuc.ds2020.entities.User;
import ro.tuc.ds2020.repositories.DeviceRepository;
import ro.tuc.ds2020.repositories.UserRepository;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DeviceService {
    private static final Logger LOGGER = LoggerFactory.getLogger(DeviceService.class);
    private final DeviceRepository deviceRepository;
    private final UserRepository userRepository;

    @Autowired
    public DeviceService(DeviceRepository deviceRepository, UserRepository userRepository) {
        this.deviceRepository = deviceRepository;
        this.userRepository = userRepository;
    }

    public List<DeviceDTO> findDevices() {
        List<Device> deviceList = deviceRepository.findAll();
        return deviceList.stream()
                .map(DeviceBuilder::toDeviceDTO)
                .collect(Collectors.toList());
    }

    public void deleteAllDevicesByUserId(Integer userId) {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            List<Device> devices = deviceRepository.findAllByUser(user);
            if (!devices.isEmpty()) {
                LOGGER.info("Deleting {} devices linked to user with ID {}", devices.size(), userId);
                deviceRepository.deleteAll(devices);
            }
        } else {
            LOGGER.warn("User with ID {} not found while trying to delete devices.", userId);
        }
    }


    public List<DeviceDTO> allDevicesByUserId(Integer user_id) {
        Optional<User> user = userRepository.findById(user_id);
        if (user.isPresent()) {
            List<Device> deviceList = deviceRepository.findAllByUser(user.get());
            List<DeviceDTO> deviceDTOList = new ArrayList<>();
            for (Device device : deviceList) {
                DeviceDTO deviceDTO = DeviceBuilder.toDeviceDTO(device);
                deviceDTOList.add(deviceDTO);
            }
            return deviceDTOList;
        }
        return new ArrayList<>();
    }

    public DeviceDTO findDeviceById(Integer device_id) {
        Optional<Device> deviceOptional = deviceRepository.findById(device_id);
        if (!deviceOptional.isPresent()) {
            LOGGER.error("Device with id {} was not found in db", device_id);
            throw new ResourceNotFoundException(Device.class.getSimpleName() + " with id: " + device_id);
        }
        return DeviceBuilder.toDeviceDTO(deviceOptional.get());
    }

    public Integer insert(DeviceCreateDTO deviceCreateDTO) {
        Device device = DeviceBuilder.toEntity(deviceCreateDTO);
        device = deviceRepository.save(device);
        LOGGER.debug("Device with id {} was inserted in db", device.getId_device());
        return device.getId_device();
    }

    public Device update(Integer deviceId, DeviceCreateDTO deviceCreateDTO) {
        Optional<Device> deviceOptional = deviceRepository.findById(deviceId);
        if (!deviceOptional.isPresent()) {
            LOGGER.error("Device with id {} was not found in db", deviceId);
            return null;
        }
        Device device = deviceOptional.get();
        device.setAddress(deviceCreateDTO.getAddress());
        device.setDescription(deviceCreateDTO.getDescription());
        device.setMaxHConsump(deviceCreateDTO.getMaxHourlyConsumption());
        return deviceRepository.save(device);

    }

    public void delete(Integer deviceId) {
        Optional<Device> deviceOptional = deviceRepository.findById(deviceId);
        if (!deviceOptional.isPresent()) {
            LOGGER.error("Device with id {} was not found in db", deviceId);
            throw new ResourceNotFoundException(Device.class.getSimpleName() + " with id: " + deviceId);
        }
        deviceRepository.deleteById(deviceId);
        LOGGER.debug("Device with id {} was deleted from db", deviceId);
    }

    public boolean unlinkDeviceFromUser(Integer deviceId) {
        Device device = deviceRepository.findById(deviceId).orElse(null);

        if (device == null || device.getUser() == null) {
            return false;
        }

        device.setUser(null);
        deviceRepository.save(device);
        return true;
    }


    public boolean linkDeviceToUser(Integer deviceId, Integer userId) {
        Device device = deviceRepository.findById(deviceId).orElse(null);
        if (device == null) {
            return false;
        }
        if (device.getUser() != null) {
            return false;
        }
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return false;
        }
        device.setUser(user);
        deviceRepository.save(device);
        return true;
    }
}
