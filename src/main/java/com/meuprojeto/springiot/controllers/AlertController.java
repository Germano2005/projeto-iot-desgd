package com.meuprojeto.springiot.controllers;


import com.meuprojeto.springiot.models.AlertModel;
import com.meuprojeto.springiot.services.AlertService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alert")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @GetMapping
    public List<AlertModel> list(){
        return alertService.listMeasures();
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlertModel create(@RequestBody AlertModel alertModel){
        return alertService.createMeasure(alertModel);
    }
}
