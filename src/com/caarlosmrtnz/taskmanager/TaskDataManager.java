package com.caarlosmrtnz.taskmanager;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestor de Persistencia usando la librería JACKSON.
 * Se encarga de convertir (Serializar) objetos Java a JSON y viceversa.
 */
public class TaskDataManager {

    private final File archivo;

    // El objeto principal de Jackson
    // Configurado para que el JSON salga con saltos de línea y sangría
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    public TaskDataManager(String archivo) {
        this.archivo = new File(archivo);
    }

    /**
     * Convierte los datos de la tabla visual a una lista de objetos Task
     * y la guarda en el archivo JSON.
     */
    public void guardarDatos(TaskTableModel modelo) {

        List<Task> lista = new ArrayList<>();

        // Iteramos la tabla visual para reconstruir los objetos
        for (int i = 0; i < modelo.getRowCount(); i++) {
            int id = (int) modelo.getValueAt(i, 0);
            String desc = (String) modelo.getValueAt(i, 1);
            Boolean comp = (Boolean) modelo.getValueAt(i, 2);
            // Evitamos nulos
            lista.add(new Task(id, desc, comp != null ? comp : false));
        }

        try {
            // Jackson escribe directamente la lista al archivo.
            MAPPER.writeValue(archivo, lista);
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    null,
                    "Error al guardar el archivo:\n " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Lee el archivo JSON, lo convierte a Lista<Task> y rellena la tabla.
     */
    public void cargarDatos(TaskTableModel modelo) {
        if (!archivo.exists()) return;

        try {
            List<Task> lista = MAPPER.readValue(archivo, new TypeReference<List<Task>>(){});

            if (lista != null) {
                // Limpiamos la tabla antes de cargar para no duplicar si llamamos a esto 2 veces
                modelo.setRowCount(0);
                for (Task t : lista) {
                    modelo.addRow(new Object[]{t.getId(), t.getDescription(), t.isCompleted()});
                }
            }

        } catch (IOException e) {
            System.err.println("Error leyendo JSON: " + e.getMessage());
        }
    }

    /**
     * Reordena los IDs (1, 2, 3...) después de borrar una fila.
     */
    public void actualizarIds(TaskTableModel modelo) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            modelo.setValueAt(i + 1, i, 0);
        }
    }

}

