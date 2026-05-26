package com.taller.taller.service;

import com.taller.taller.entity.*;
import com.taller.taller.repository.*;
import org.springframework.beans.factory.annotation.Autowired; // Crea constructores
import org.springframework.stereotype.Service;                 // Determina que es cada cosa(Entidad/Servicio/Controlador)
import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository repository;
    
    public List<Task> obtenerTodas() {
        return repository.findAll();
    }

    public Task guardar(Task task) {
        return repository.save(task);
    }

    public Task obtenerPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Task actualizar(Long id, Task task){
        Task actual = repository.findById(id).orElse(null);
        if (task != null) {
            actual.setTitulo(task.getTitulo());
            actual.setDescripcion(task.getDescripcion());
            actual.setCompletado(task.isCompletado());
            actual.setPrioridad(task.getPrioridad());
            return repository.save(actual);
        }
        return null;
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    public List<Task> obtenerCompletadas() {
        return repository.findByCompletado(true);
    }

    public Task crear() {
        return repository.save(new Task());
    }
}
