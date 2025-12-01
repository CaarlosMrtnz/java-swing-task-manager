package com.caarlosmrtnz.taskmanager;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/**
 * Renderizador personalizado para cambiar el color y la fuente
 * de las filas basándose en si la tarea está completada o no.
 */
public class TaskRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent (JTable table, Object value,
                                                    boolean isSelected, boolean hasFocus,
                                                    int row, int column) {

        // 1. Obtenemos el componente base (la etiqueta estándar)
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        // 2. Leemos el estado de "Completada" directamente del modelo
        // Usamos Boolean.class para evitar NullPointerException si el valor es nulo
        Boolean comletada = (Boolean) table.getModel().getValueAt(row, 2);

        // 3. Aplicamos lógica visual
        if (Boolean.TRUE.equals(comletada)) {
            c.setForeground(Color.green); // Verde si está hecha
            c.setFont(c.getFont().deriveFont(Font.ITALIC));
        } else {
            c.setForeground(Color.GRAY); // Gris si está pendiente
            c.setFont(c.getFont().deriveFont(Font.PLAIN));
        }

        // 4. Mantenemos el color de selección original
        if (isSelected) {
            c.setBackground(new Color(175, 216, 230));
        } else {
            c.setBackground(Color.WHITE);
        }

        return c;

    }

}
