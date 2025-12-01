package com.caarlosmrtnz.taskmanager;

/**
 * Clase que representa una entidad de Tarea.
 * Jackson usará esta clase para mapear el JSON:
 * { "id": 1, "description": "Hola", "completed": false }
 *
 * @author caarlosmrtnz
 * @version 1.0.0
 */
public class Task {

    private int id;
    private String description;
    private boolean completed;

    // Constructor vacío requerido por Jackson Databind.
    public Task() {}

    /*
     * Constructor completo para crear nuevas tareas desde la aplicación.
     *
     * @param id Identificador numérico de la tarea.
     * @param description Texto descriptivo de la tarea.
     * @param completed Estado inicial de la tarea.
     */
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
