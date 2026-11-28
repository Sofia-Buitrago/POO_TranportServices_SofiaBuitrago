package Domain1.View;

import domain.Airplane;
import domain.Boat;
import domain.Bus;
import domain.Taxi;
import domain.TransportService;
import domain.Train;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static TransportService[] services = new TransportService[10];
    private static int count = 0;

    public static void main(String[] args) {
        int option = 0;
        do {
            showMenu();
            try {
                option = readInt("Seleccione una opción: ");
                executeOption(option);
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un valor numérico válido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (option != 5);
    }

    private static void showMenu() {
        System.out.println("\n----- SERVICIOS DE TRANSPORTE -----");
        System.out.println("1. Crear un servicio");
        System.out.println("2. Mostrar todos los servicios");
        System.out.println("3. Consultar un servicio por id");
        System.out.println("4. Calcular el total de las tarifas");
        System.out.println("5. Salir");
    }

    private static void executeOption(int option) {
        switch (option) {
            case 1:
                createService();
                break;
            case 2:
                showAllServices();
                break;
            case 3:
                searchService();
                break;
            case 4:
                showTotalFare();
                break;
            case 5:
                System.out.println("Programa finalizado.");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    private static void createService() {
        if (count == services.length) {
            System.out.println("No hay espacio para más servicios.");
            return;
        }
        System.out.println("1. Taxi");
        System.out.println("2. Bus");
        System.out.println("3. Train");
        System.out.println("4. Airplane");
        System.out.println("5. Boat");
        int type = readInt("Seleccione el tipo de servicio: ");
        if (type < 1 || type > 5) {
            System.out.println("Tipo de servicio no válido.");
            return;
        }
        int id = readInt("Id: ");
        if (findById(id) != null) {
            System.out.println("Ya existe un servicio con ese id.");
            return;
        }
        services[count] = buildService(type, id);
        count++;
        System.out.println("Servicio creado correctamente.");
    }

    private static TransportService buildService(int type, int id) {
        switch (type) {
            case 1:
                return new Taxi(id, readDouble("Tarifa base: "),
                        readDouble("Valor por km: "), readDouble("Distancia (km): "));
            case 2:
                return new Bus(id, readDouble("Tarifa por pasajero: "),
                        readInt("Número de pasajeros: "));
            case 3:
                return new Train(id, readDouble("Valor por km: "),
                        readDouble("Distancia (km): "), readDouble("Cargo fijo: "));
            case 4:
                return new Airplane(id, readDouble("Tarifa base: "),
                        readDouble("Valor por kg: "), readDouble("Peso del equipaje (kg): "));
            default:
                return new Boat(id, readDouble("Tarifa base: "),
                        readDouble("Valor por km: "), readDouble("Distancia (km): "),
                        readDouble("Cargo de embarque: "));
        }
    }

    private static void showAllServices() {
        if (count == 0) {
            System.out.println("No hay servicios almacenados.");
            return;
        }
        for (int i = 0; i < count; i++) {
            showService(services[i]);
        }
    }

    private static void searchService() {
        int id = readInt("Id del servicio: ");
        TransportService service = findById(id);
        if (service == null) {
            System.out.println("No existe un servicio con ese id.");
        } else {
            showService(service);
        }
    }

    private static void showTotalFare() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += services[i].calculateFare();
        }
        System.out.printf("Total de las tarifas: %.2f%n", total);
    }

    private static void showService(TransportService service) {
        System.out.println("\n" + service);
        System.out.printf("Tarifa calculada: %.2f%n", service.calculateFare());
    }

    private static TransportService findById(int id) {
        for (int i = 0; i < count; i++) {
            if (services[i].getId() == id) {
                return services[i];
            }
        }
        return null;
    }

    private static int readInt(String message) {
        System.out.print(message);
        return Integer.parseInt(scanner.nextLine());
    }

    private static double readDouble(String message) {
        System.out.print(message);
        return Double.parseDouble(scanner.nextLine());
    }
}