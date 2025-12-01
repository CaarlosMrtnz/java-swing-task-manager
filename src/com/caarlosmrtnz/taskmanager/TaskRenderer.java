package com.caarlosmrtnz.taskmanager;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/**
 * Renderizador personalizado para cambiar el color y la fuente
 * de las filas basándose en si la tarea está completada o no.
 *
 * @author CaarlosMrtnz
 */
public class TaskRenderer extends DefaultTableCellRenderer {

    /**
     * Sobrescribe el método de pintado de celda para aplicar estilos personalizados.
     *
     * @param table La tabla que invoca el renderizador.
     * @param value El valor del objeto en la celda.
     * @param isSelected Si la celda está seleccionada actualmente.
     * @param hasFocus Si la celda tiene el foco.
     * @param row Índice de la fila.
     * @param column Índice de la columna.
     * @return Component El componente visual configurado (normalmente un JLabel).
     */
    @Override
    public Component getTableCellRendererComponent (JTable table, Object value,
                                                    boolean isSelected, boolean hasFocus,
                                                    int row, int column) {

        // Obtenemos el componente base (la etiqueta estándar)
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        // Obtenemos el estado de completado de forma segura del modelo
        Boolean comletada = (Boolean) table.getModel().getValueAt(row, 2);

        // Aplicamos lógica visual
        if (Boolean.TRUE.equals(comletada)) {
            c.setForeground(Color.green); // Verde si está hecha
            c.setFont(c.getFont().deriveFont(Font.ITALIC));
        } else {
            c.setForeground(Color.GRAY); // Gris si está pendiente
            c.setFont(c.getFont().deriveFont(Font.PLAIN));
        }

        // Mantenemos el estilo de selección original
        if (isSelected) {
            c.setBackground(new Color(175, 216, 230));
        } else {
            c.setBackground(Color.WHITE);
        }

        return c;

    }

}
