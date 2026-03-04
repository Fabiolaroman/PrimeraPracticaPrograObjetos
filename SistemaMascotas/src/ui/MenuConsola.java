package ui;

import logica.ServicioMascota;

import java.util.Scanner;

public class MenuConsola {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ServicioMascota servicio = new ServicioMascota();
        int opcion;

        do {
            System.out.println("\n=== MENÚ ===");
            System.out.println("1. Registrar mascota");
            System.out.println("2. Asociar dispositivo");
            System.out.println("3. Registrar ubicación");
            System.out.println("4. Consultar mascota");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Especie: ");
                    String especie = scanner.nextLine();
                    System.out.print("Estado: ");
                    String estado = scanner.nextLine();

                    servicio.registrarMascota(id, nombre, especie, estado);
                    System.out.println("Mascota registrada correctamente.");
                    break;

                case 2:
                    System.out.print("ID Mascota: ");
                    String idMascota = scanner.nextLine();
                    System.out.print("Código dispositivo: ");
                    String codigo = scanner.nextLine();
                    System.out.print("Estado dispositivo: ");
                    String estadoDisp = scanner.nextLine();

                    if (servicio.asociarDispositivo(idMascota, codigo, estadoDisp)) {
                        System.out.println("Dispositivo asociado correctamente.");
                    } else {
                        System.out.println("Error al asociar dispositivo.");
                    }
                    break;

                case 3:
                    System.out.print("ID Mascota: ");
                    String idM = scanner.nextLine();
                    System.out.print("ID Registro: ");
                    String idReg = scanner.nextLine();
                    System.out.print("Ubicación: ");
                    String ubicacion = scanner.nextLine();

                    if (servicio.registrarUbicacion(idM, idReg, ubicacion)) {
                        System.out.println("Ubicación registrada.");
                    } else {
                        System.out.println("Error al registrar ubicación.");
                    }
                    break;

                case 4:
                    System.out.print("ID Mascota: ");
                    String idConsulta = scanner.nextLine();
                    var mascota = servicio.buscarMascota(idConsulta);

                    if (mascota != null) {
                        System.out.println(mascota);
                    } else {
                        System.out.println("Mascota no encontrada.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);
    }
}