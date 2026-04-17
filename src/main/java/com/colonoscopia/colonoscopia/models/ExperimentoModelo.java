package com.colonoscopia.colonoscopia.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "experimentos_modelo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExperimentoModelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_experimento")
    private Integer idExperimento;

    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "id_modelo")
    private ModeloIA modelo;
}