package com.meuprojeto.springiot.services;

import com.meuprojeto.springiot.models.SensorModel;
import com.meuprojeto.springiot.repositories.SensorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SensorService {

    private final SensorRepository sensorRepository;

    public SensorService(SensorRepository sensorRepository) {
        this.sensorRepository = sensorRepository;
    }

    public List<SensorModel> listSensors(){
        return sensorRepository.findAll();
    }

    public SensorModel cerateSensor(SensorModel sensorModel){
        return sensorRepository.save(sensorModel);

    }
}
