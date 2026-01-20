package com.meuprojeto.springiot.repositories;


import com.meuprojeto.springiot.models.DeviceModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceRepository extends JpaRepository<DeviceModel, String> {
}
