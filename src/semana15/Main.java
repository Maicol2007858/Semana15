/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana15;

/**
 *
 * @author DELL
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<String> estudiantes = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Agregar estudiante
    public static void agregarEstudiante() {
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();
        estudiantes.add(nombre);
        System.out.println("Estudiante agregado");
    }

    // Mostrar estudiantes
    public static void mostrarEstudiantes() {
        System.out.println("\nLista de estudiantes:");
        for (String est : estudiantes) {
            System.out.println(est);
        }
    }

    // Buscar estudiante
    public static void buscarEstudiante() {
        System.out.print("Ingrese nombre a buscar: ");
        String nombre = sc.nextLine();

        if (estudiantes.contains(nombre)) {
            System.out.println("El estudiante si existe");
        } else {
            System.out.println("No encontrado");
        }
    }

    // Eliminar estudiante
    public static void eliminarEstudiante() {
        System.out.print("Ingrese nombre a eliminar: ");
        String nombre = sc.nextLine();

        if (estudiantes.remove(nombre)) {
            System.out.println("Estudiante eliminado");
        } else {
            System.out.println("No existe ese estudiante");
        }
    }

    public static void main(String[] args) {

        // 👇 20 estudiantes ya cargados
        estudiantes.add("Juan");
        estudiantes.add("Maria");
        estudiantes.add("Carlos");
        estudiantes.add("Luis");
        estudiantes.add("Ana");
        estudiantes.add("Pedro");
        estudiantes.add("Sofia");
        estudiantes.add("Jorge");
        estudiantes.add("Lucia");
        estudiantes.add("Miguel");
        estudiantes.add("Daniela");
        estudiantes.add("Andres");
        estudiantes.add("Valeria");
        estudiantes.add("Fernando");
        estudiantes.add("Camila");
        estudiantes.add("Diego");
        estudiantes.add("Elena");
        estudiantes.add("Pablo");
        estudiantes.add("Gabriela");
        estudiantes.add("Ricardo");

        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Mostrar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Eliminar estudiante");
            System.out.println("5. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    agregarEstudiante();
                    break;
                case 2:
                    mostrarEstudiantes();
                    break;
                case 3:
                    buscarEstudiante();
                    break;
                case 4:
                    eliminarEstudiante();
                    break;
                case 5:
                    System.out.println("Programa finalizado");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 5);
    }
}