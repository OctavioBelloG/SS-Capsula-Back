package com.colonoscopia.colonoscopia.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "metricas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Metrica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_metrica")
    private Integer idMetrica;

    @Column(name = "valor_precision")
    private Float valorPrecision;

    @Column(name = "valor_cobertura")
    private Float valorCobertura;

    @Column(name = "valor_evaluacion")
    private Float valorEvaluacion;

    @ManyToOne
    @JoinColumn(name = "id_modelo")
    private ModeloIA modelo;
}