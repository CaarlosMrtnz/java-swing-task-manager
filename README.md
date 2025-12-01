# ✅ Java swing task manager

> **Gestor de tareas de escritorio desarrollado en Java, con persistencia JSON y arquitectura modular.**

---

## 📖 Características principales

* **💾 Persistencia JSON:** Las tareas se guardan automáticamente en `tareas.json` usando `Jackson ObjectMapper`.
* **🎨 UI dinámica:**
    * **Visualización condicional**: Uso de `TaskRenderer` para cambiar estilos (verde/cursiva) según el estado.
    * **Edición directa**: Checkboxes interactivos integrados en la tabla.
* **🛠 CRUD completo:** Sistema de Creación, Lectura, Edición y Eliminación con reordenamiento automático de IDs.
* **⚡ Optimización:** Instancia única (static) de ObjectMapper para mejorar el rendimiento.

## 📂 Arquitectura del proyecto

El código está organizado en el paquete `com.caarlosmrtnz.taskmanager`, dividiendo las responsabilidades:

| Archivo | Responsabilidad                                                                              |
| :--- |:---------------------------------------------------------------------------------------------|
| **`Main.java`** | Punto de entrada. Inicia el hilo seguro de Swing (`EDT`).                                    |
| **`TaskFrame.java`** | **(Vista/Controlador)** Gestiona la ventana, botones y eventos de usuario.                   |
| **`TaskDataManager.java`** | **(Persistencia)** Gestiona la E/S del JSON usando Jackson.                                  |
| **`TaskTableModel.java`** | **(Modelo)** Define la estructura de la tabla y los tipos de datos (Boolean/String).         |
| **`TaskRenderer.java`** | **(UI)** Personalización visual (colores y fuentes).                                         |
| **`Task.java`** | **(POJO)** Objeto de transferencia de datos mapeado al JSON.                                 |

## 🛠️ Stack tecnológico

* **Java JDK 17+**
* **Java Swing:** (javax.swing)
* **Jackson Databind (2.15+):** (Librería externa para JSON)

## 🚀 Cómo ejecutar el proyecto

1.  **Clonar el repositorio:**
    ```bash
    git clone [https://github.com/CaarlosMrtnz/java-swing-task-manager.git](https://github.com/CaarlosMrtnz/java-swing-task-manager.git)
    ```
2.  **Importar en IntelliJ IDEA:**
    * Abrir el proyecto.
    * Asegurarse de que el SDK de Java está configurado (versión 17 o superior recomendada).
3.  **Añadir Dependencias (Jackson):**
    * El proyecto requiere las librerías de Jackson (`jackson-databind`, `core`, `annotations`).
    * **Nota**: Si no usas gestor de dependencias, añádelas manualmente al classpath desde `Project Structure > Libraries`.
4.  **Ejecutar:**
    * Ejecuta la clase `Main.java`.

## 📝 Formato de datos (JSON)

El archivo `tareas.json` generado automáticamente tiene este formato:

```json
[
  {
    "id": 1,
    "description": "Terminar el proyecto de Java",
    "completed": true
  },
  {
    "id": 2,
    "description": "Subir código a GitHub",
    "completed": false
  }
] 
```

---

*Proyecto de portafolio diseñado para demostrar la implementación de arquitectura limpia, patrones de diseño y persistencia de datos en Java.*