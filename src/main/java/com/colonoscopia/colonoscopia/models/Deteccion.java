package com.colonoscopia.colonoscopia.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "detecciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Deteccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_deteccion")
    private Integer idDeteccion;

    private String coordenadas;
    private Float confianza;

    @ManyToOne
    @JoinColumn(name = "id_preprocesada")
    private ImagenPreprocesada imagenPreprocesada;

    @ManyToOne
    @JoinColumn(name = "id_modelo")
    private ModeloIA modelo;

    @ManyToOne
    @JoinColumn(name = "id_lesion")
    private TipoLesion lesion;
}