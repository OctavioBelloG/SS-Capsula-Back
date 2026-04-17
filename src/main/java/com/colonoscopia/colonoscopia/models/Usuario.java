package com.colonoscopia.colonoscopia.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    private String nombre;

    @Column(unique = true)
    private String correo;

    private String rol;

    @OneToMany(mappedBy = "usuario")
    @JsonIgnore
    private List<Anonimizacion> anonimizaciones;

    @OneToMany(mappedBy = "usuario")
    @JsonIgnore
    private List<EtiquetaManual> etiquetas;
}