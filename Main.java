
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Clase Main: punto de entrada con menu interactivo
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Vehicle> vehicles = initializeVehicles();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Consultar vehiculo");
            System.out.println("2. Calcular impuesto");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // Consumir newline

            switch (option) {
                case 1:
                    consultVehicle(scanner, vehicles);
                    break;
                case 2:
                    calculateTax(scanner, vehicles);
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    return;
                default:
                    System.out.println("Opcion invalida.");
            }
        }
    }

    // Inicializar lista de vehiculos
    private static List<Vehicle> initializeVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new Vehicle("Toyota", "Corolla", 20000000.0));
        vehicles.add(new Vehicle("Honda", "Civic", 22000000.0));
        vehicles.add(new Vehicle("Ford", "Focus", 18000000.0));
        return vehicles;
    }

    // Consultar vehiculo por marca y modelo
    private static void consultVehicle(Scanner scanner, List<Vehicle> vehicles) {
        System.out.print("Ingrese marca: ");
        String brand = scanner.nextLine();
        System.out.print("Ingrese modelo: ");
        String model = scanner.nextLine();

        for (Vehicle v : vehicles) {
            if (v.getBrand().equalsIgnoreCase(brand) && v.getModel().equalsIgnoreCase(model)) {
                System.out.println("Vehiculo encontrado: " + v);
                return;
            }
        }
        System.out.println("Vehiculo no encontrado.");
    }

    // Calcular impuesto con descuentos
    private static void calculateTax(Scanner scanner, List<Vehicle> vehicles) {
        System.out.print("Ingrese marca: ");
        String brand = scanner.nextLine();
        System.out.print("Ingrese modelo: ");
        String model = scanner.nextLine();

        Vehicle vehicle = null;
        for (Vehicle v : vehicles) {
            if (v.getBrand().equalsIgnoreCase(brand) && v.getModel().equalsIgnoreCase(model)) {
                vehicle = v;
                break;
            }
        }

        if (vehicle == null) {
            System.out.println("Vehiculo no encontrado.");
            return;
        }

        System.out.print("Aplicar descuento pronto pago? (s/n): ");
        boolean earlyPayment = scanner.nextLine().equalsIgnoreCase("s");
        System.out.print("Aplicar descuento servicio publico? (s/n): ");
        boolean publicService = scanner.nextLine().equalsIgnoreCase("s");
        System.out.print("Aplicar descuento traslado cuenta? (s/n): ");
        boolean accountTransfer = scanner.nextLine().equalsIgnoreCase("s");

        TaxCalculator.calculateTax(vehicle, earlyPayment, publicService, accountTransfer);
    }
}
