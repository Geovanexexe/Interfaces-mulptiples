package deber2p1;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Clase principal del programa.
 * Aquí se maneja el menú para probar los métodos de los vehículos.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Terrestre camioneta = new Terrestre(0, 180, 4, Terrestre.Uso.CIVIL);
        Acuatico motoAcuatica = new Acuatico(0, 120, Acuatico.Tipo.SUPERFICIE, 2);

        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Configurar Camioneta");
            System.out.println("2. Configurar Moto Acuática");
            System.out.println("3. Acelerar/Frenar Camioneta");
            System.out.println("4. Acelerar/Frenar Moto Acuática");
            System.out.println("5. Mostrar Camioneta");
            System.out.println("6. Mostrar Moto Acuática");
            System.out.println("7. Calcular Revoluciones del Motor");
            System.out.println("8. Recomendar Velocidad de la Vela");
            System.out.println("9. Salir");
            System.out.print("Elija una opción: ");

            int opcion = leerEntero(sc);

            switch (opcion) {
                case 1 -> configurarCamioneta(sc, camioneta);
                case 2 -> configurarMotoAcuatica(sc, motoAcuatica);
                case 3 -> moverVehiculo(sc, camioneta);
                case 4 -> moverVehiculo(sc, motoAcuatica);
                case 5 -> camioneta.imprimir();
                case 6 -> motoAcuatica.imprimir();
                case 7 -> {
                    System.out.print("Ingrese fuerza: ");
                    int fuerza = leerEntero(sc);
                    System.out.print("Ingrese radio: ");
                    int radio = leerEntero(sc);
                    System.out.println("Revoluciones = " + camioneta.calcularRevolucionesMotor(fuerza, radio));
                }
                case 8 -> {
                    System.out.print("Velocidad del viento: ");
                    int vv = leerEntero(sc);
                    System.out.println(motoAcuatica.recomendarVelocidad(vv));
                }
                case 9 -> salir = true;
                default -> System.out.println("Opción inválida, intente de nuevo.");
            }
        }
        System.out.println("Programa finalizado.");
        sc.close();
    }

    private static void configurarCamioneta(Scanner sc, Terrestre c) {
        System.out.print("Velocidad actual: ");
        int va = leerEntero(sc);
        System.out.print("Velocidad máxima: ");
        int vmax = leerEntero(sc);
        System.out.print("Número de llantas: ");
        int ll = leerEntero(sc);
        System.out.print("Uso (1=MILITAR, 2=CIVIL): ");
        int u = leerEntero(sc);

        c.setVelocidadMaxima(vmax);
        c.setLlantas(ll);
        c.setUso(u == 1 ? Terrestre.Uso.MILITAR : Terrestre.Uso.CIVIL);

        int cambio = va - c.getVelocidadActual();
        if (cambio >= 0) c.acelerar(cambio); else c.frenar(-cambio);

        System.out.println("Camioneta configurada correctamente.");
    }

    private static void configurarMotoAcuatica(Scanner sc, Acuatico m) {
        System.out.print("Velocidad actual: ");
        int va = leerEntero(sc);
        System.out.print("Velocidad máxima: ");
        int vmax = leerEntero(sc);
        System.out.print("Tipo (1=SUPERFICIE, 2=SUBMARINO): ");
        int t = leerEntero(sc);
        System.out.print("Capacidad de pasajeros: ");
        int cap = leerEntero(sc);

        m.setVelocidadMaxima(vmax);
        m.setTipo(t == 2 ? Acuatico.Tipo.SUBMARINO : Acuatico.Tipo.SUPERFICIE);
        m.setCapacidadPasajeros(cap);

        int cambio = va - m.getVelocidadActual();
        if (cambio >= 0) m.acelerar(cambio); else m.frenar(-cambio);

        System.out.println("Moto acuática configurada correctamente.");
    }

    private static void moverVehiculo(Scanner sc, Vehiculo v) {
        System.out.print("1. Acelerar  2. Frenar: ");
        int op = leerEntero(sc);
        System.out.print("Cantidad (km/h): ");
        int cant = leerEntero(sc);

        if (op == 1) v.acelerar(cant);
        else if (op == 2) v.frenar(cant);
        else System.out.println("Opción inválida.");
    }

    private static int leerEntero(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.print("Valor incorrecto, intente nuevamente: ");
            }
        }
    }
}
