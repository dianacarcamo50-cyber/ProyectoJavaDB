/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectojavadb;
import java.util.Scanner;

/**
 *
 * @author Garme
 */
public class ProyectoJavaDB {

    public static void main(String[] args) {
        AlumnoDAO alumnos = new AlumnoDAO();
        try (Scanner teclado = new Scanner(System.in)) {
            int opcion;
            do {
                System.out.println("\n=== CRUD DE ALUMNOS ===");
                System.out.println("1. Registrar\n2. Listar\n3. Actualizar\n4. Eliminar\n0. Salir");
                System.out.print("Elige una opción: ");
                if (!teclado.hasNextInt()) {
                    System.out.println("Ingresa un número válido.");
                    teclado.nextLine();
                    opcion = -1;
                    continue;
                }
                opcion = teclado.nextInt();
                teclado.nextLine();
                switch (opcion) {
                    case 1:
                        System.out.print("Nombre: ");
                        String nombre = teclado.nextLine();
                        System.out.print("Correo: ");
                        String correo = teclado.nextLine();
                        alumnos.crear(nombre, correo);
                        break;
                    case 2:
                        alumnos.listar();
                        break;
                    case 3:
                        System.out.print("ID del alumno: ");
                        if (!teclado.hasNextInt()) {
                            System.out.println("Ingresa un ID válido.");
                            teclado.nextLine();
                            break;
                        }
                        int idActualizar = teclado.nextInt();
                        teclado.nextLine();
                        System.out.print("Nuevo nombre: ");
                        String nuevoNombre = teclado.nextLine();
                        System.out.print("Nuevo correo: ");
                        String nuevoCorreo = teclado.nextLine();
                        alumnos.actualizar(idActualizar, nuevoNombre, nuevoCorreo);
                        break;
                    case 4:
                        System.out.print("ID del alumno: ");
                        if (!teclado.hasNextInt()) {
                            System.out.println("Ingresa un ID válido.");
                            teclado.nextLine();
                            break;
                        }
                        int idEliminar = teclado.nextInt();
                        teclado.nextLine();
                        System.out.print("¿Eliminar este alumno? (s/n): ");
                        if (teclado.nextLine().equalsIgnoreCase("s")) {
                            alumnos.eliminar(idEliminar);
                        } else {
                            System.out.println("Eliminación cancelada.");
                        }
                        break;
                    case 0:
                        System.out.println("Programa finalizado.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } while (opcion != 0);
        }
    }
}
