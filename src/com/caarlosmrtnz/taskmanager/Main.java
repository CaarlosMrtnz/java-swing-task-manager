package com.caarlosmrtnz.taskmanager;

import javax.swing.*;

/**
 * Clase principal. Su única responsabilidad es arrancar la aplicación
 * dentro del hilo seguro de Swing (Event Dispatch Thread).
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TaskFrame().setVisible(true);
        });
    }
}
