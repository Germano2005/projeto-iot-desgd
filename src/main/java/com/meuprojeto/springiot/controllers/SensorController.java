package com.meuprojeto.springiot.controllers;


import com.meuprojeto.springiot.models.SensorModel;
import com.meuprojeto.springiot.services.SensorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sensors")
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }


    @GetMapping
    public List<SensorModel> list(){
        return sensorService.listSensors();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SensorModel create(@RequestBody SensorModel sensorModel){
        return sensorService.cerateSensor(sensorModel);
    }
}
