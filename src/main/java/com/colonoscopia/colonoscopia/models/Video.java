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
@Table(name = "videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_video")
    private Integer idVideo;

    @Column(name = "ruta_video")
    private String rutaVideo;

    private Integer duracion;

    @ManyToOne
    @JoinColumn(name = "id_estudio")
    private Estudio estudio;

    @OneToMany(mappedBy = "video")
    @JsonIgnore
    private List<ImagenOriginal> imagenes;
}