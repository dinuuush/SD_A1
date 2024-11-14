package ro.tuc.ds2020.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ro.tuc.ds2020.dtos.DeviceDTO;
import ro.tuc.ds2020.entities.Device;
import ro.tuc.ds2020.services.DeviceService;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@CrossOrigin
public class DeviceController {
    private final DeviceService deviceService;

    @Autowired
    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping("/admin/devices/getDevices")
    public ResponseEntity<List<DeviceDTO>> getDevices() {
        List<DeviceDTO> deviceList = deviceService.findDevices();
        if(deviceList.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(deviceList, HttpStatus.OK);
    }

    @PostMapping("/admin/devices/insertDevice")
    public ResponseEntity<Integer> insertDevice(@RequestBody DeviceDTO deviceDTO) {
        Integer deviceId = deviceService.insert(deviceDTO);
        return new ResponseEntity<>(deviceId, HttpStatus.CREATED);
    }

    @GetMapping("/admin/devices/getDevice/{id}")
    public ResponseEntity<DeviceDTO> getDevice(@PathVariable("id") Integer deviceId) {
        DeviceDTO device = deviceService.findDeviceById(deviceId);
        return new ResponseEntity<>(device, HttpStatus.OK);
    }

    @PutMapping(value = "/admin/devices/updateDevice/{id}")
    public ResponseEntity<String> updateDevice(@PathVariable("id") Integer deviceId, @Valid @RequestBody DeviceDTO deviceDTO) {
        Device updatedDeviceId = deviceService.update(deviceId, deviceDTO);
        if(updatedDeviceId == null) {
            return new ResponseEntity<>("Device could not be updated",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("Updated device", HttpStatus.OK);
    }
    @GetMapping("/user/devices/{userId}")
    public ResponseEntity<List<DeviceDTO>> getUserDevices(@PathVariable("userId") Integer userId) {
        List<DeviceDTO> userDevices = deviceService.allDevicesByUserId(userId);
        if (userDevices.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(userDevices, HttpStatus.OK);
    }


    @DeleteMapping("/admin/devices/deleteDevice/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable("id") Integer deviceId) {
        deviceService.delete(deviceId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
