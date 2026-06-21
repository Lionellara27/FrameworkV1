package lara.framework;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Framework {
    private List<Accion> acciones;

    public Framework() {
        this.acciones = new ArrayList<>();
    }

    public void inicializar(String rutaConfigFile) {
        try (BufferedReader br = new BufferedReader(new FileReader(rutaConfigFile))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // Buscamos la línea que tiene las clases
                if (linea.startsWith("acciones:")) {
                    String clasesNombres = linea.substring("acciones:".length()).trim();
                    String[] clases = clasesNombres.split(";");

                    for (String nombreClase : clases) {
                        //aca hacemos la instancia a partir del String
                        Class<?> clazz = Class.forName(nombreClase.trim());
                        Accion accion = (Accion) clazz.getDeclaredConstructor().newInstance();
                        acciones.add(accion);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error al cargar la configuración: " + e.getMessage());
        }
    }

    public void ejecutarMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nBienvenido, estas son sus opciones:");
            for (int i = 0; i < acciones.size(); i++) {
                Accion a = acciones.get(i);
                System.out.println((i + 1) + ". " + a.nombreItemMenu() + " (" + a.descripcionItemMenu() + ")");
            }
            int opcionSalir = acciones.size() + 1;
            System.out.println(opcionSalir + ". Salir");
            System.out.print("Ingrese una opcion: ");

            try {
                int opcion = Integer.parseInt(scanner.nextLine());
                if (opcion == opcionSalir) {
                    System.out.println("saliendo del framework...");
                    break;
                } else if (opcion > 0 && opcion <= acciones.size()) {
                    System.out.println("----------------------------------------");
                    acciones.get(opcion - 1).ejecutar();
                    System.out.println("----------------------------------------");
                } else {
                    System.out.println("opcion incorrecta, intente nuevamente.");
                }
            } catch (Exception e) {
                System.out.println("pls ingrese un numero valido");
            }
        }
        scanner.close();
    }
}