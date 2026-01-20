package com.meuprojeto.springiot.repositories;

import com.meuprojeto.springiot.models.SensorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SensorRepository extends JpaRepository<SensorModel, Long> {
}
