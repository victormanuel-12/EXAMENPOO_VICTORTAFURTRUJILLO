package com.spring;

import java.util.Scanner;
import java.util.UUID;
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static MovieRentalSystem system = new MovieRentalSystem();

    public static void main(String[] args) {
        // Inicializar con datos de ejemplo usando la clase separada
        AgregarAutomaticoDatos cargador = new AgregarAutomaticoDatos();
        cargador.cargarDatos(system);

        boolean running = true;
        while (running) {
            showMenu();
            int option = readValidOption();

            switch (option) {
                case 1:
                    addMovie();
                    break;
                case 2:
                    registerCustomer();
                    break;
                case 3:
                    rentMovie();
                    break;
                case 4:
                    returnMovie();
                    break;
                case 5:
                    system.showAllItems();
                    break;
                case 6:
                    system.showAllCustomers();
                    break;
                case 7:
                    System.out.println("\n¡Gracias por usar el sistema de renta de películas!");
                    running = false;
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  SISTEMA DE RENTA DE PELÍCULAS        ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("1. Agregar película (addItem)");
        System.out.println("2. Registrar cliente (registerCustomer)");
        System.out.println("3. Rentar película (rentMovieToCustomer)");
        System.out.println("4. Devolver película (returnMovie)");
        System.out.println("5. Mostrar películas (showAllItems)");
        System.out.println("6. Mostrar clientes (showAllCustomers)");
        System.out.println("7. Salir");
        System.out.print("\nSeleccione una opción: ");
    }

    private static int readValidOption() {
        while (true) {
            try {
                int option = Integer.parseInt(scanner.nextLine());
                if (option >= 1 && option <= 7) {
                    return option;
                } else {
                    System.out.print("Opción inválida. Ingrese un número entre 1 y 7: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Ingrese un número: ");
            }
        }
    }

    private static void addMovie() {
        System.out.println("\n--- AGREGAR NUEVA PELÍCULA ---");

        System.out.print("Título: ");
        String title = scanner.nextLine();

        System.out.print("Director: ");
        String director = scanner.nextLine();

        int duration = readPositiveInteger("Duración (minutos): ");

        System.out.print("Clasificación por edad (G, PG, PG-13, R, etc.): ");
        String ageRating = scanner.nextLine();

        System.out.print("Género: ");
        String genre = scanner.nextLine();

        Movie movie = new Movie(title, director, duration, ageRating, genre);
        system.addItem(movie);

    }

    private static void registerCustomer() {
        System.out.println("\n--- REGISTRAR NUEVO CLIENTE ---");

        System.out.print("Nombre del cliente: ");
        String name = scanner.nextLine();

        Customer customer = new Customer(name);
        system.registerCustomer(customer);

    }

    private static void rentMovie() {
        System.out.println("\n--- RENTAR PELÍCULA ---");

        // Mostrar películas disponibles
        System.out.println("\nPelículas disponibles:");
        boolean hayDisponibles = false;
        for (RentalItem item : system.getRentalItems()) {
            if (item.isAvailable()) {
                System.out.println("ID: " + item.getItemID() + " - " + item.getItemName());
                hayDisponibles = true;
            }
        }

        if (!hayDisponibles) {
            System.out.println("No hay películas disponibles en este momento.");
            return;
        }

        System.out.print("\nIngrese el ID de la película: ");
        UUID movieID = readUUID();

        // Mostrar clientes
        System.out.println("\nClientes registrados:");
        for (Customer customer : system.getCustomers()) {
            System.out.println("ID: " + customer.getCustomerID() + " - " + customer.getCustomerName());
        }

        System.out.print("\nIngrese el ID del cliente: ");
        UUID customerID = readUUID();

        system.rentMovieToCustomer(movieID, customerID);
    }

    private static void returnMovie() {
        System.out.println("\n--- DEVOLVER PELÍCULA ---");

        // Mostrar clientes con películas rentadas
        System.out.println("\nClientes con películas rentadas:");
        boolean hayRentas = false;
        for (Customer customer : system.getCustomers()) {
            if (!customer.getRentedMovies().isEmpty()) {
                System.out.println("\nCliente: " + customer.getCustomerName() + " (ID: " + customer.getCustomerID() + ")");
                System.out.println("Películas rentadas:");
                for (Movie movie : customer.getRentedMovies()) {
                    System.out.println("  - ID: " + movie.getItemID() + " - " + movie.getItemName());
                }
                hayRentas = true;
            }
        }

        if (!hayRentas) {
            System.out.println("No hay películas rentadas en este momento.");
            return;
        }

        System.out.print("\nIngrese el ID de la película a devolver: ");
        UUID movieID = readUUID();

        System.out.print("Ingrese el ID del cliente: ");
        UUID customerID = readUUID();

        system.returnMovie(movieID, customerID);
    }

    private static UUID readUUID() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return UUID.fromString(input);
            } catch (IllegalArgumentException e) {
                System.out.print("UUID inválido. Intente nuevamente: ");
            }
        }
    }

    private static int readPositiveInteger(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(scanner.nextLine());
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Debe ingresar un número positivo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número.");
            }
        }
    }
}