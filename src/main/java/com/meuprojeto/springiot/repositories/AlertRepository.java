package com.meuprojeto.springiot.repositories;

import com.meuprojeto.springiot.models.AlertModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertRepository extends JpaRepository<AlertModel, Long> {
}
