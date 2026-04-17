package com.colonoscopia.colonoscopia.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "procesos_preprocesamiento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcesoPreprocesamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proceso")
    private Integer idProceso;

    @Column(name = "nombre_proceso")
    private String nombreProceso;

    @OneToMany(mappedBy = "proceso")
    @JsonIgnore
    private List<ImagenProceso> imagenes;
}