package de.lubowiecki.spingtasks;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks") // Name der DB-Tabelle
public class Task {

    @Id // Primärschlüssel
    @GeneratedValue // Autoincrement
    private long id;

    @Column(length = 150, nullable = false)
    private String name;

    @Column(length = 1000, nullable = true)
    private String description;

    private LocalDateTime createdAt;

    @JsonIgnore // Wird bei der Ausgabe als JSON ignoriert
    private LocalDateTime doneAt;

    public Task() {
        this.createdAt = LocalDateTime.now();
    }

    public Task(String name, String description) {
        this.name = name;
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getDoneAt() {
        return doneAt;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setDoneAt(LocalDateTime doneAt) {
        this.doneAt = doneAt;
    }

    public boolean isDone() {
        if(doneAt != null) {
            return true;
        }
        return false;
    }

    public void toggleStatus() {
        if(isDone()) {
            doneAt = null;
        }
        else {
            doneAt = LocalDateTime.now();
        }
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Task{");
        sb.append("id=").append(id);
        sb.append(", name='").append(name).append('\'');
        sb.append(", description='").append(description).append('\'');
        sb.append(", createdAt=").append(createdAt);
        sb.append(", doneAt=").append(doneAt);
        sb.append('}');
        return sb.toString();
    }
}
