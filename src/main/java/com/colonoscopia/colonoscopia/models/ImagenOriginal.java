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
@Table(name = "imagenes_originales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImagenOriginal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imagen")
    private Integer idImagen;

    @Column(name = "ruta_archivo")
    private String rutaArchivo;

    @Column(name = "frame_numero")
    private Integer frameNumero;

    @Column(name = "esta_anonimizada")
    private Boolean estaAnonimizada;

    @ManyToOne
    @JoinColumn(name = "id_video")
    private Video video;

    @OneToMany(mappedBy = "imagen")
    @JsonIgnore
    private List<Anonimizacion> anonimizaciones;

    @OneToOne(mappedBy = "imagenOriginal")
    @JsonIgnore
    private ImagenPreprocesada preprocesada;
}