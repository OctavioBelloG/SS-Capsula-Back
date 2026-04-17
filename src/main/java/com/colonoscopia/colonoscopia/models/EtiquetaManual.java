package com.colonoscopia.colonoscopia.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "etiquetas_manuales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EtiquetaManual {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_etiqueta")
    private Integer idEtiqueta;

    private String coordenadas;

    @ManyToOne
    @JoinColumn(name = "id_preprocesada")
    private ImagenPreprocesada imagenPreprocesada;

    @ManyToOne
    @JoinColumn(name = "id_lesion")
    private TipoLesion lesion;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
}