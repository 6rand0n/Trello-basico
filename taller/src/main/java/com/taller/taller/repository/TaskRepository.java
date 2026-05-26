package com.taller.taller.repository;

import com.taller.taller.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;   // Proporciona métodos CRUD y de consulta para la entidad Task
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByCompletado(boolean completado);
    List<Task> findByTituloContaining(String titulo);
    
}
