package com.caarlosmrtnz.taskmanager;

import javax.swing.table.DefaultTableModel;

/**
 * Modelo de datos personalizado para la JTable.
 * Define qué columnas existen y cómo se comportan.
 */
public class TaskTableModel extends DefaultTableModel {

    private static final String[] COLUMNAS = {"ID", "TAREA", "COMPLETADA"};

    public TaskTableModel() {
        super(COLUMNAS, 0); // 0 filas iniciales
    }

    /**
     * Define qué tipo de objeto hay en cada columna.
     * Swing usa esto para elegir el renderizador por defecto.
     * Si devolvemos Boolean.class, Swing pintará un CheckBox automáticamente.
     */
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == 2) {
            return Boolean.class;
        }
        return String.class;
    }

    /**
     * Define qué celdas puede editar el usuario haciendo doble click.
     * Solo permitimos editar el CheckBox (columna 2).
     * El texto se edita vía botón "Editar", no directo en la celda.
     */
    @Override
    public boolean isCellEditable(int row, int column) {
        return column == 2;
    }

}
