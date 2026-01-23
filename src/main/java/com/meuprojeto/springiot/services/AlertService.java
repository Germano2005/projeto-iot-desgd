package com.meuprojeto.springiot.services;


import com.meuprojeto.springiot.models.AlertModel;
import com.meuprojeto.springiot.repositories.AlertRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlertService {

    private final AlertRepository alertRepository;

    public AlertService(AlertRepository alertRepository) {
        this.alertRepository = alertRepository;
    }

    public List<AlertModel> listMeasures(){
        return alertRepository.findAll();
    }

    public AlertModel createMeasure(AlertModel alertModel){
        return alertRepository.save(alertModel);
    }
}
