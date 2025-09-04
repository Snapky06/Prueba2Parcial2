
package prueba2parcial1;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class gestorTareas {
    private static final String NOMBRE_ARCHIVO = "tareas.txt";

    public void agregarTarea(String descripcion) {
        List<String> tareas = leerTareas();
        tareas.add("[ ] " + descripcion);
        guardarTareas(tareas);
    }


    public String completarTarea(int numeroTarea) {
        List<String> tareas = leerTareas();
        int indice = numeroTarea - 1;

        if (indice >= 0 && indice < tareas.size()) {
            String tareaOriginal = tareas.get(indice);
            
            if (tareaOriginal.startsWith("[ ]")) {
                String tareaModificada = tareaOriginal.replace("[ ]", "[✓]");
                tareas.set(indice, tareaModificada);
                guardarTareas(tareas);
                return tareaOriginal.replace("[ ] ", "");
            }
        }
        return null; 
    }


    public List<String> leerTareas() {
        List<String> tareas = new ArrayList<>();
        File archivo = new File(NOMBRE_ARCHIVO);

        if (!archivo.exists()) {
            return tareas;
        }

        try (FileReader lector = new FileReader(archivo);
             BufferedReader buffer = new BufferedReader(lector)) {
            String linea;
            while ((linea = buffer.readLine()) != null) {
                tareas.add(linea);
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo.");
        }
        return tareas;
    }

    private void guardarTareas(List<String> tareas) {
        try (FileWriter escritor = new FileWriter(NOMBRE_ARCHIVO)) {
            for (String tarea : tareas) {
                escritor.write(tarea + System.lineSeparator());
            }
        } catch (IOException e) {
            System.err.println("Error al guardar el archivo.");
        }
    }
}