package com.meuprojeto.springiot.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.meuprojeto.springiot.models.enuns.ETypeDevice;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "device_entity")
public class DeviceModel {

    @Id
    private String serial;

    private float latitude;

    private float longitude;

    @Enumerated(EnumType.STRING)
    @JsonProperty("e_type_device")
    private ETypeDevice eTypeDevice;

    private String createAt;

    private String updateAt;
}
