package com.colonoscopia.colonoscopia.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "imagen_proceso")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImagenProceso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_preprocesada")
    private ImagenPreprocesada imagenPreprocesada;

    @ManyToOne
    @JoinColumn(name = "id_proceso")
    private ProcesoPreprocesamiento proceso;
}