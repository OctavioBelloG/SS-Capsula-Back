package com.colonoscopia.colonoscopia.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "modelos_ia")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ModeloIA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_modelo")
    private Integer idModelo;

    @Column(name = "nombre_modelo")
    private String nombreModelo;

    private String version;

    @Column(name = "fecha_entrenamiento")
    private LocalDate fechaEntrenamiento;

    @OneToMany(mappedBy = "modelo")
    @JsonIgnore
    private List<ExperimentoModelo> experimentos;

    @OneToMany(mappedBy = "modelo")
    @JsonIgnore
    private List<Deteccion> detecciones;

    @OneToMany(mappedBy = "modelo")
    @JsonIgnore
    private List<Metrica> metricas;
}