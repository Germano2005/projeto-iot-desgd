package com.meuprojeto.springiot.repositories;


import com.meuprojeto.springiot.models.MeasureModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MeasureRepository extends JpaRepository<MeasureModel, Long> {
}
