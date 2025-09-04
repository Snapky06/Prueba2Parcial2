
package prueba2parcial1;

import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        gestorTareas gestor = new gestorTareas();
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("GESTOR DE TAREAS");
            System.out.println("====================");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Mostrar tareas");
            System.out.println("3. Completar tarea");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Ingresa la nueva tarea: ");
                    String nuevaTarea = scanner.nextLine();
                    gestor.agregarTarea(nuevaTarea);
                    System.out.println("\n? Tarea agregada: " + nuevaTarea);
                    break;
                case 2:
                    mostrarListaDeTareas(gestor);
                    break;
                case 3:
                    mostrarListaDeTareas(gestor);
                    
                    System.out.print("Numero de tarea a completar: ");
                    int numCompletar = scanner.nextInt();
                    scanner.nextLine(); 
                    
                    String tareaCompletada = gestor.completarTarea(numCompletar);
                    
                    if (tareaCompletada != null) {
                        System.out.println("\n? Tarea completada: " + tareaCompletada);
                    } else {
                        System.out.println("\n? Numero de tarea no valido o la tarea ya estaba completada.");
                    }
                    break;
                case 4:
                    System.out.println("Adios!");
                    break;
                default:
                    System.out.println("? Opcion no valida.");
                    break;
            }
            System.out.println();
        }
        scanner.close();
    }

    public static void mostrarListaDeTareas(gestorTareas gestor) {
        System.out.println("\nLISTA DE TAREAS");
        System.out.println("====================");
        List<String> tareas = gestor.leerTareas();
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println((i + 1) + ". " + tareas.get(i));
            }
        }
    }
}