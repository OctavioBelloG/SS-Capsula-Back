package com.colonoscopia.colonoscopia.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tipos_lesion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoLesion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lesion")
    private Integer idLesion;

    @Column(name = "nombre_lesion")
    private String nombreLesion;

    private String descripcion;

    @OneToMany(mappedBy = "lesion")
    @JsonIgnore
    private List<EtiquetaManual> etiquetas;

    @OneToMany(mappedBy = "lesion")
    @JsonIgnore
    private List<Deteccion> detecciones;
}