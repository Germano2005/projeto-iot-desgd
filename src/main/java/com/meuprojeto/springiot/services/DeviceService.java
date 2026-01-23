package com.meuprojeto.springiot.services;


import com.meuprojeto.springiot.models.DeviceModel;
import com.meuprojeto.springiot.repositories.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public List<DeviceModel> listDevices(){
        return deviceRepository.findAll();
    }

    public DeviceModel createDevice(DeviceModel deviceModel){
        return deviceRepository.save(deviceModel);

    }
}
