package com.taller.taller.controller;
import com.taller.taller.entity.Task;
import com.taller.taller.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org. springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")

public class TaskController {
    @Autowired
    private TaskService service;
    
    @GetMapping
    public String getMethodName(@RequestParam String param){
        return new String();
    }

    @GetMapping("/{id}")
    public Task obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @PostMapping()
    public Task guardar(@RequestBody Task task) {
        return service.guardar(task);
    }

    @PutMapping("/{id}")
    public Task actualizar(@PathVariable Long id, @RequestBody Task task) {
        return service.actualizar(id, task);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @GetMapping("/done/{completado}")
    public List<Task> obtenerCompletadas(@PathVariable boolean completado) {
        return service.obtenerCompletadas();
    }
}
