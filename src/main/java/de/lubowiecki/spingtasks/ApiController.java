package de.lubowiecki.spingtasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1")
public class ApiController {

    //private final List<Task> tasks = new ArrayList<>();

    @Autowired // Der Server weist automatisch ein passendes Objekt zu
    private TaskRepository repo;

//    @RequestMapping("hallo") // http://localhost:8080/hallo
//    public String sagHallo() {
//        return "Hallo Spring";
//    }
//
//    @RequestMapping("moin") // http://localhost:8080/moin
//    public String sagMoin() {
//        return "Moin Moin";
//    }

    // HTTP Methoden
    // GET - Fragt eine Resource ab
    // POST - Neue Resource erzeugen
    // PUT - Ändert eine Resource
    // DELTE - Löscht eine Resource
    // HEAD - Fragt die Verfügbarkeit einer URL ab

    // @GetMapping - GET
    // @PostMapping - POST
    // @PutMapping - PUT
    // @DeleteMapping - DELETE
    // @RequestMapping - Für alle HTTP-Mthoden

    // Mapping beschreibt unter welcher URL die Methode von Außen aufgerufen werden kann
    @GetMapping("tasks/{id}") // http://localhost:8080/api/v1/tasks/1
    public List<Task> getTask(@PathVariable long id) {
//        return tasks.stream()
//                .filter(t -> t.getId() == id)
//                .toList();

        Optional<Task> opt = repo.findById(id);
        if(opt.isPresent()) {
            return List.of(opt.get());
        }
        return new ArrayList<>();
    }

    @PostMapping("tasks/add") // http://localhost:8080/tasks/add
    public Task addTask(@RequestBody Task task) {
        //tasks.add(task);
        repo.save(task); // Der Task bekommt von der DB eine ID zugewiesen
        return task;
    }

    @GetMapping("tasks") // http://localhost:8080/tasks
    public List<Task> getAllTasks() {
        // return tasks;
        return repo.findAll();
    }

    @DeleteMapping("tasks/{id}") // http://localhost:8080/tasks/1
    public List<Task> deleteTask(@PathVariable long id) {
//        tasks.removeIf(t -> t.getId() == id);
//        return tasks;
        repo.deleteById(id);
        return repo.findAll();
    }
}
