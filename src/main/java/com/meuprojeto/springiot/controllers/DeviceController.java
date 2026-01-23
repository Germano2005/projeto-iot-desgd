package com.meuprojeto.springiot.controllers;


import com.meuprojeto.springiot.models.DeviceModel;
import com.meuprojeto.springiot.services.DeviceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping
    public List<DeviceModel> list(){
        return deviceService.listDevices();
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DeviceModel create(@RequestBody DeviceModel deviceModel){
        return deviceService.createDevice(deviceModel);
    }
}
