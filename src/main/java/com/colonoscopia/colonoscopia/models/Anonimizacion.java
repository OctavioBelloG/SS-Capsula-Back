package com.colonoscopia.colonoscopia.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "anonimizaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Anonimizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_anonimizacion")
    private Integer idAnonimizacion;

    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "id_imagen")
    private ImagenOriginal imagen;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
}