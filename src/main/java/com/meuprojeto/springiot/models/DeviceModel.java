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
    @Column(name = "serial")
    private String serial;

    @Column(name = "latitude", nullable = false)
    private float latitude;

    @Column(name = "longitude", nullable = false)
    private float longitude;

    @Column(name = "eTypeDevice", nullable = false)
    @Enumerated(EnumType.STRING)
    @JsonProperty("e_type_device")
    private ETypeDevice eTypeDevice;

    @Column(name = "createAt", nullable = false)
    private String createAt;

    @Column(name = "updateAt", nullable = false)
    private String updateAt;
}
