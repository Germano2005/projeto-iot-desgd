package com.meuprojeto.springiot.services;


import com.meuprojeto.springiot.models.MeasureModel;
import com.meuprojeto.springiot.repositories.MeasureRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeasureService {

    private final MeasureRepository measureRepository;

    public MeasureService(MeasureRepository measureRepository) {
        this.measureRepository = measureRepository;
    }

    public List<MeasureModel> listMeasures(){
        return measureRepository.findAll();
    }

    public MeasureModel createMeasure(MeasureModel measureModel){
        return measureRepository.save(measureModel);
    }
}
