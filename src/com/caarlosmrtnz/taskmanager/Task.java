package com.caarlosmrtnz.taskmanager;

/**
 * Clase que representa una tarea.
 * Jackson usará esta clase para mapear el JSON:
 * { "id": 1, "description": "Hola", "completed": false }
 */
public class Task {

    private int id;
    private String description;
    private boolean completed;

    // Constructor vacío para Jackson
    public Task() {}

    // Constructor
    public Task (int id, String description, boolean completed) {
        this.id = id;
        this.description = description;
        this.completed = completed;
    }

    // Getters y setters
    public int getId() { return id; }
    public String getDescription() { return description; }
    public boolean isCompleted() { return completed; }

    public void setId(int id) { this.id = id; }
    public void setDescription(String description) { this.description = description; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
