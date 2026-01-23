package com.meuprojeto.springiot.models;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.meuprojeto.springiot.models.enuns.ETypeAlert;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "alert_entity")
public class AlertModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String createdAt;

    private String updatedAt;

    @Enumerated(EnumType.STRING)
    @JsonProperty(namespace = "type_alert")
    private ETypeAlert typeAlert;

    private boolean resolved;
}
