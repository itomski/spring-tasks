package de.lubowiecki.spingtasks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller // Liefert HTML-Seiten aus
public class MainController {

    @Autowired
    private TaskRepository repo;

    @GetMapping("") // http://localhost:8080
    public String home(Model model) { // Model kommuniziert mit dem Template
        // Werte als Schlüssel-Wert-Paare, die an die Vorlage übermittelt werden
        model.addAttribute("title", "Aufgabenübersicht");
        model.addAttribute("headline", "Aufgabenübersicht");
        model.addAttribute("tasks", repo.findAll());
        model.addAttribute("showTable", true);
        return "standard"; // Name der Vorlage im resources/templates Ordner
    }

    @GetMapping("insert") // http://localhost:8080/insert
    public String services(Model model) {
        model.addAttribute("title", "Neuer Eintrag");
        model.addAttribute("headline", "Neuer Eintrag");
        model.addAttribute("showForm", true);
        return "standard";
    }

    @PostMapping("add") // http://localhost:8080/add
    public String addTask(String name, String description) {
        repo.save(new Task(name, description));
        return "redirect:/"; // Umleitung
    }

    @GetMapping("delete/{id}") // http://localhost:8080/delete/1
    public String deleteTask(@PathVariable long id) {
        repo.deleteById(id);
        return "redirect:/"; // Umleitung
    }

    @GetMapping("toggle/{id}") // http://localhost:8080/taggle/1
    public String toggleTaskStatus(@PathVariable long id) {
        repo.findById(id).ifPresent(t -> {
            t.toggleStatus();
            repo.save(t);
        });
        return "redirect:/"; // Umleitung
    }
}
