package com.caarlosmrtnz.taskmanager;

import javax.swing.*;

/**
 * Clase principal. Su única responsabilidad es arrancar la aplicación
 * dentro del hilo seguro de Swing (Event Dispatch Thread).
 *
 * @author CaarlosMrtnz
 * @version 1.0.0
 */
public class Main {

    /**
     * Método principal que arranca la aplicación.
     * Utiliza {@link SwingUtilities#invokeLater} para garantizar la seguridad de hilos.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TaskFrame().setVisible(true);
        });
    }
}
