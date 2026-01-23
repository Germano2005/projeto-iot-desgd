package com.meuprojeto.springiot.controllers;


import com.meuprojeto.springiot.models.MeasureModel;
import com.meuprojeto.springiot.services.MeasureService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/measures")
public class MeasureController {

    private final MeasureService measureService;

    public MeasureController(MeasureService measureService) {
        this.measureService = measureService;
    }

    @GetMapping
    public List<MeasureModel> list(){
        return measureService.listMeasures();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MeasureModel create(@RequestBody MeasureModel measureModel){
        return measureService.createMeasure(measureModel);
    }
}
