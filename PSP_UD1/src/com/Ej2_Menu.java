package com;

import java.util.Scanner;

public class Ej2_Menu {

	public static void main(String[] args) throws Exception {

		Scanner sc = new Scanner(System.in);
        int opcion;
        
        String comando = "";

        do {
		
            System.out.println("\n--- MENÚ DEL SISTEMA ---");
            System.out.println("1. Muestra toda la información del sistema (uname -a)");
            System.out.println("2. Muestra el nombre del host y detalles relacionados (hostnamectl)");
            System.out.println("3. Lista la información de la arquitectura de la CPU (lscpu)");
            System.out.println("4. Muestra la hora del sistema (timedatectl status)");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpia el buffer
		
		switch (opcion) {
		
		case 1:
			comando = "uname -a";
			break;
			
		case 2:
				
			comando = "hostnamectl";
			break;
			
		case 3:
			
			comando = "lscpu";
			break;
			
		case 4:

			comando = "timedatectl status";
			break;
			
		case 5:
             System.out.println("Saliendo del menú...");
             break;

         default:
             System.out.println("Opción no válida. Intente de nuevo.");
             
             }
		
			if (opcion >= 1 && opcion <= 4) {
				// Aquí usamos tu Utils.sh() exactamente como está definido (devuelve List<String>)
				int return_code = new ProcessBuilder(Utils.sh(comando))
						.inheritIO() // muestra la salida directamente en la consola
						.start()
						.waitFor();

				if (return_code == 0) {
					System.out.println("\n Proceso finalizado correctamente.\n");
				} else {
					System.out.println("\n Error al ejecutar el proceso. Código: " + return_code + "\n");
				}
			}

        } while (opcion != 5);

        sc.close();
	}
}