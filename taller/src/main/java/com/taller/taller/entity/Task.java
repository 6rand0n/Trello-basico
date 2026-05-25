package com.taller.taller.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Tasks")
@Data

public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descripcion;
    private boolean completado;
    private String prioridad;
}