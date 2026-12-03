package de.lubowiecki.spingtasks;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // Liefert HTML-Seiten aus
public class MainController {

    @GetMapping("") // http://localhost:8080
    public String home(Model model) { // Model kommuniziert mit dem Template
        // Werte als Schlüssel-Wert-Paare, die an die Vorlage übermittelt werden
        model.addAttribute("title", "Startseite");
        model.addAttribute("headline", "Herzlich Willkommen");
        model.addAttribute("content", "Dies und Das...");
        return "standard"; // Name der Vorlage im resources/templates Ordner
    }

    @GetMapping("services") // http://localhost:8080/services
    public String services(Model model) {
        model.addAttribute("title", "Services");
        model.addAttribute("headline", "Unser Service für Sie");
        model.addAttribute("content", "Bal bla bla...");
        return "standard";
    }

    @GetMapping("team") // http://localhost:8080/team
    public String team(Model model) {
        model.addAttribute("title", "Team");
        model.addAttribute("headline", "Wir geben alles für Sie");
        model.addAttribute("content", "...Abcde...");
        return "standard";
    }

    @GetMapping("contact") // http://localhost:8080/contact
    public String contact(Model model) {
        model.addAttribute("title", "Kontakt");
        model.addAttribute("headline", "Schreiben Sie uns");
        model.addAttribute("content", "...Aber bitte nicht so viel...");
        return "standard";
    }
}
