import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalRover {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Rover> rovers = new ArrayList<>();
        int actual = -1; // índice del rover seleccionado

        System.out.println("======================================");
        System.out.println("   CLI de Prueba - Clase Rover");
        System.out.println("======================================");

        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenú principal");
            System.out.println("1) Crear Rover");
            System.out.println("2) Listar Rovers");
            System.out.println("3) Seleccionar Rover actual");
            System.out.println("4) Mover Rover (← ↑ → ↓)");
            System.out.println("5) Recargar potencia");
            System.out.println("6) Consultar posición");
            System.out.println("7) Ver potencia disponible");
            System.out.println("8) Consultar Estado (toString)");
            System.out.println("9) Consultar cantidad Rovers");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            switch (op) {
                case "1": { // Crear rover
                    System.out.print("Nombre del rover: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Potencia inicial (enter para 25.0): ");
                    String linea = sc.nextLine().trim();
                    Rover r;
                    if (linea.isEmpty()) {
                        r = new Rover(nombre);
                    } else {
                        double p;
                        try {
                            p = Double.parseDouble(linea);
                        } catch (NumberFormatException e) {
                            System.out.println("Número inválido, se usará 25.0");
                            p = 25.0;
                        }
                        r = new Rover(nombre, p);
                    }
                    rovers.add(r);
                    actual = rovers.size() - 1;
                    System.out.println("Rover creado y seleccionado (índice " + actual + ").");
                    break;
                }
                
                
                
                case "2": { // Listar
                    if (rovers.isEmpty()) {
                        System.out.println("No hay rovers creados.");
                    } else {
                        System.out.println("Índice | Posición | Potencia disp.");
                        for (int i = 0; i < rovers.size(); i++) {
                            Rover r = rovers.get(i);
                            System.out.printf("  %d    | %s | %.2f%n",
                                    i,
                                    r.consultarPosicionActual(),
                                    r.getPotenciaDisponible());
                        }
                    }
                    break;
                }
                case "3": { // Seleccionar
                    if (rovers.isEmpty()) {
                        System.out.println("Cree un rover primero.");
                        break;
                    }
                    System.out.print("Índice del rover a seleccionar: ");
                    String idxS = sc.nextLine().trim();
                    try {
                        int idx = Integer.parseInt(idxS);
                        if (idx >= 0 && idx < rovers.size()) {
                            actual = idx;
                            System.out.println("Rover índice " + actual + " seleccionado.");
                        } else {
                            System.out.println("Índice fuera de rango.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Índice inválido.");
                    }
                    break;
                }
                case "4": { // Mover
                    if (actual < 0 || rovers.isEmpty()) {
                        System.out.println("Debe crear y seleccionar un rover primero.");
                        break;
                    }
                    Rover r = rovers.get(actual);
                    System.out.println("Movimiento: 1) Izquierda  2) Arriba  3) Derecha  4) Abajo");
                    System.out.print("Elija: ");
                    String m = sc.nextLine().trim();
                    switch (m) {
                        case "1": r.moverIzquierda(); break;
                        case "2": r.moverArriba(); break;
                        case "3": r.moverDerecha(); break;
                        case "4": r.moverAbajo(); break;
                        default: System.out.println("Opción de movimiento inválida."); break;
                    }
                    System.out.println(r.consultarPosicionActual());
                    System.out.printf("Potencia disponible: %.2f%n", r.getPotenciaDisponible());
                    break;
                }
                case "5": { // Recargar
                    if (actual < 0 || rovers.isEmpty()) {
                        System.out.println("Debe crear y seleccionar un rover primero.");
                        break;
                    }
                    System.out.print("Unidades de potencia a recargar: ");
                    String s = sc.nextLine().trim();
                    double u;
                    try {
                        u = Double.parseDouble(s);
                    } catch (NumberFormatException e) {
                        System.out.println("Número inválido, no se recargó.");
                        break;
                    }
                    rovers.get(actual).recargarUnidadesPotencia(u);
                    System.out.printf("Potencia disponible: %.2f%n", rovers.get(actual).getPotenciaDisponible());
                    break;
                }
                case "6": { // Posición
                    if (actual < 0 || rovers.isEmpty()) {
                        System.out.println("Debe crear y seleccionar un rover primero.");
                        break;
                    }
                    System.out.println(rovers.get(actual).consultarPosicionActual());
                    break;
                }
                case "7": { // Potencia
                    if (actual < 0 || rovers.isEmpty()) {
                        System.out.println("Debe crear y seleccionar un rover primero.");
                        break;
                    }
                    System.out.printf("Potencia disponible: %.2f%n", rovers.get(actual).getPotenciaDisponible());
                    break;
                }
                case "8": { // toString
                    if (actual < 0 || rovers.isEmpty()) {
                        System.out.println("Debe crear y seleccionar un rover primero.");
                        break;
                    }
                    System.out.println(rovers.get(actual).toString());
                    break;
                }
                case "9": { //CantidadRovers
                    if (actual < 0 || rovers.isEmpty()) {
                        System.out.println("Debe crear y seleccionar un rover primero.");
                        break;
                    }
                    System.out.println(rovers.get(actual).getContadorRovers());
                    break;
 
                }
                case "0": {
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                }
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}