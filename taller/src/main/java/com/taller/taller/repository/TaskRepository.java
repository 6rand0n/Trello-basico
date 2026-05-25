package com.taller.taller.repository;

import com.taller.taller.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByCompletada(boolean completado);
    List<Task> findByTituloContaining(String titulo);
    
}
