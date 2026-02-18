package com.pe.idat.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Table(name = "instructores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Instructor implements Serializable { //Serializa (convierte a bytes, los objetos de esta clase)

    private static final long serialVersionUID = 1l; //crea un objeto

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long instructorId;

    @Column
    private String nombre;
    @Column
    private String apellidos;
    @Column
    private Double salario;
}
