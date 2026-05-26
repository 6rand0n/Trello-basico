package com.taller.taller.entity;

import java.util.List;
import jakarta.persistence.*;   // Anotaciones de JPA para definir la entidad y su mapeo a la base de datos
import lombok.Data;             // Crea getters y setters, constructores, toString, etc. (Lombok)

@Entity
@Table(name = "Users")
@Data

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String correo;

    @OneToMany(mappedBy = "usuario")
    private List<Task> tareas;
}
