package com.caarlosmrtnz.taskmanager;

import javax.swing.table.DefaultTableModel;

/**
 * Modelo de datos personalizado para la JTable.
 * Define la estructura de columnas y los tipos de datos específicos
 * para permitir el renderizado de Checkboxes.
 *
 * @author CaarlosMrtnz
 * @see javax.swing.table.DefaultTableModel
 */
public class TaskTableModel extends DefaultTableModel {

    /* Nombres de las columnas visibles en la tabla. */
    private static final String[] COLUMNAS = {"ID", "TAREA", "COMPLETADA"};

    /*
     * Constructor que inicializa el modelo con las columnas predefinidas
     * y cero filas.
     */
    public TaskTableModel() {
        super(COLUMNAS, 0); // 0 filas iniciales
    }

    /**
     * Define qué tipo de objeto hay en cada columna.
     * Swing usa esto para elegir el renderizador por defecto.
     * Si devolvemos Boolean.class, Swing pintará un CheckBox automáticamente.
     *
     * @param columnIndex Índice de la columna consultada.
     * @return Class<?> El tipo de dato (Boolean.class o String.class).
     */
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == 2) {
            return Boolean.class;
        }
        return String.class;
    }

    /**
     * Controla qué celdas son editables por el usuario.
     *
     * @param row Índice de la fila.
     * @param column Índice de la columna.
     * @return true solo si es la columna de "Completada" (índice 2).
     */
    @Override
    public boolean isCellEditable(int row, int column) {
        return column == 2;
    }

}
