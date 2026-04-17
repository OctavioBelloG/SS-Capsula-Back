package com.colonoscopia.colonoscopia.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "imagenes_preprocesadas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImagenPreprocesada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_preprocesada")
    private Integer idPreprocesada;

    @Column(name = "ruta_mejorada")
    private String rutaMejorada;

    @OneToOne
    @JoinColumn(name = "id_imagen_original")
    private ImagenOriginal imagenOriginal;

    @OneToMany(mappedBy = "imagenPreprocesada")
    @JsonIgnore
    private List<ImagenProceso> procesos;

    @OneToMany(mappedBy = "imagenPreprocesada")
    @JsonIgnore
    private List<EtiquetaManual> etiquetas;

    @OneToMany(mappedBy = "imagenPreprocesada")
    @JsonIgnore
    private List<Deteccion> detecciones;
}