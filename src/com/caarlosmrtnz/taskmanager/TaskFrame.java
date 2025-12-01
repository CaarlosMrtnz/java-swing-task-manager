package com.caarlosmrtnz.taskmanager;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana Principal.
 * Une la vista (Swing) con el modelo (TaskTableModel) y los datos (TaskDataManager).
 *
 * @author CaarlosMrtnz
 * @version 1.0.0
 */
public class TaskFrame extends JFrame {

    private final TaskTableModel modelo;
    private final TaskDataManager dataManager;

    /**
     * Constructor principal.
     * Configura la ventana, inicializa dependencias y carga los datos.
     *
     * @author CaarlosMrtnz
     * @version 1.0.0
     */
    public TaskFrame() {
        super("Gestor de tareas");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(200, 200, 255));

        // Inicialización de dependencias
        modelo = new TaskTableModel();
        // Instanciamos el manager apuntando al archivo .json
        dataManager = new TaskDataManager("tareas.json");

        // Configuramos la tabla
        JTable table = new JTable(modelo);
        table.setDefaultRenderer(Object.class, new TaskRenderer());

        // Listener detecta cambios en las celdas
        modelo.addTableModelListener(e -> {
            // Si la columna modificada es la 2 (Completada), guardamos automáticamente
            if (e.getColumn() == 2) {
                dataManager.guardarDatos(modelo);
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        // Agregamos el panel superior
        JTextField campo = new JTextField();
        JButton botonAdd = new JButton("Agregar tarea");
        botonAdd.setBackground(new Color(100, 100, 150));
        botonAdd.setForeground(Color.WHITE);

        JPanel panelSuperior = new JPanel(new BorderLayout(5, 5));
        panelSuperior.setBackground(new Color(230, 230, 250));
        panelSuperior.add(campo, BorderLayout.CENTER);
        panelSuperior.add(botonAdd, BorderLayout.EAST);
        add(panelSuperior, BorderLayout.NORTH);

        // Agregamos el panel inferior
        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton editar = new JButton("Editar");
        JButton eliminar = new JButton("Eliminar");
        panelBotones.add(editar);
        panelBotones.add(eliminar);
        add(panelBotones, BorderLayout.SOUTH);

        // Carga inicial
        dataManager.cargarDatos(modelo); // Se lee el JSON y con ello se pinta la tabla

        // Eventos

        // Botón de agregar
        botonAdd.addActionListener(e -> {
            String tarea = campo.getText().trim();
            if(!tarea.isEmpty()) {
                int id = modelo.getRowCount() + 1;
                modelo.addRow(new Object[]{id, tarea, false});

                campo.setText("");
                campo.requestFocus();

                dataManager.guardarDatos(modelo);
            }
        });

        // Botón de editar
        editar.addActionListener(e -> {
            int fila = table.getSelectedRow();
            if (fila != -1) {
                String actual = (String) modelo.getValueAt(fila, 1);
                String nuevaTarea = JOptionPane.showInputDialog(this, "Editar tarea: ", actual);

                if (nuevaTarea != null && !nuevaTarea.isEmpty()) {
                    modelo.setValueAt(nuevaTarea.trim(), fila, 1);
                    dataManager.guardarDatos(modelo); // Guardar tras editar
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una tarea para editar");
            }
        });

        // Botón de eliminar
        eliminar.addActionListener(e -> {
            int fila = table.getSelectedRow();
            if (fila != -1) {
                modelo.removeRow(fila); // Borramos de la tabla visual
                dataManager.actualizarIds(modelo); // Reordenamos IDs
                dataManager.guardarDatos(modelo); // Guardamos la nueva lista limpia
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una tarea para eliminar");
            }
        });


    }

}
