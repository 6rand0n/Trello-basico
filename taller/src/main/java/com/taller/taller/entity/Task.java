package com.taller.taller.entity;

import jakarta.persistence.*;   // Anotaciones de JPA para definir la entidad y su mapeo a la base de datos
import lombok.Data;             // Crea getters y setters, constructores, toString, etc. (Lombok)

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