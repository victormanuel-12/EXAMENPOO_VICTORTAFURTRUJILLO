package com.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
class MovieRentalSystem {
    private List<RentalItem> rentalItems;
    private List<Customer> customers;

    public MovieRentalSystem() {
        this.rentalItems = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    // Añadir nuevo ítem al sistema
    // Añadir nuevo ítem al sistema
    public void addItem(RentalItem item) {
        // Verificar si ya existe una película con el mismo nombre (sin espacios adelante y atrás)
        String itemNameTrimmed = item.getItemName().trim();
        for (RentalItem existingItem : rentalItems) {
            if (existingItem.getItemName().trim().equalsIgnoreCase(itemNameTrimmed)) {
                System.out.println("✗ Error: Ya existe una película con el nombre '" + itemNameTrimmed + "'");
                return;
            }
        }
        // Guardar el nombre sin espacios adelante y atrás
        item.setItemName(itemNameTrimmed);
        rentalItems.add(item);
        System.out.println("✓ Ítem añadido exitosamente: " + item.getItemName());
    }

    // Registrar nuevo cliente
    public void registerCustomer(Customer customer) {
        // Verificar si ya existe un cliente con el mismo nombre (sin espacios adelante y atrás)
        String customerNameTrimmed = customer.getCustomerName().trim();
        for (Customer existingCustomer : customers) {
            if (existingCustomer.getCustomerName().trim().equalsIgnoreCase(customerNameTrimmed)) {
                System.out.println("✗ Error: Ya existe un cliente con el nombre '" + customerNameTrimmed + "'");
                return;
            }
        }
        // Guardar el nombre sin espacios adelante y atrás
        customer.setCustomerName(customerNameTrimmed);
        customers.add(customer);
        System.out.println("✓ Cliente registrado exitosamente: " + customer.getCustomerName());
    }

    // Rentar película a un cliente
    public void rentMovieToCustomer(UUID movieID, UUID customerID) {
        Movie movie = findMovieByID(movieID);
        Customer customer = findCustomerByID(customerID);

        if (movie == null) {
            System.out.println("✗ Error: Película no encontrada.");
            return;
        }

        if (customer == null) {
            System.out.println("✗ Error: Cliente no encontrado.");
            return;
        }

        if (!movie.isAvailable()) {
            System.out.println("✗ Error: La película '" + movie.getItemName() + "' no está disponible.");
            return;
        }

        // Rentar la película
        movie.setAvailable(false);
        customer.addRentedMovie(movie);
        System.out.println("✓ Película '" + movie.getItemName() + "' rentada exitosamente a " + customer.getCustomerName());
    }

    // Procesar devolución de película
    public void returnMovie(UUID movieID, UUID customerID) {
        Movie movie = findMovieByID(movieID);
        Customer customer = findCustomerByID(customerID);

        if (movie == null) {
            System.out.println("✗ Error: Película no encontrada.");
            return;
        }

        if (customer == null) {
            System.out.println("✗ Error: Cliente no encontrado.");
            return;
        }

        if (!customer.getRentedMovies().contains(movie)) {
            System.out.println("✗ Error: El cliente no tiene rentada esta película.");
            return;
        }

        // Devolver la película
        movie.setAvailable(true);
        customer.removeRentedMovie(movie);
        System.out.println("✓ Película '" + movie.getItemName() + "' devuelta exitosamente por " + customer.getCustomerName());
    }

    // Mostrar todos los ítems
    public void showAllItems() {
        if (rentalItems.isEmpty()) {
            System.out.println("No hay ítems registrados en el sistema.");
            return;
        }

        System.out.println("\n========== LISTA DE PELÍCULAS ==========");
        for (RentalItem item : rentalItems) {
            item.showDetails();
        }
    }

    // Mostrar todos los clientes
    public void showAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No hay clientes registrados en el sistema.");
            return;
        }

        System.out.println("\n========== LISTA DE CLIENTES ==========");
        for (Customer customer : customers) {
            customer.showCustomerDetails();
        }
    }

    // Métodos auxiliares
    private Movie findMovieByID(UUID movieID) {
        for (RentalItem item : rentalItems) {
            if (item instanceof Movie && item.getItemID().equals(movieID)) {
                return (Movie) item;
            }
        }
        return null;
    }

    private Customer findCustomerByID(UUID customerID) {
        for (Customer customer : customers) {
            if (customer.getCustomerID().equals(customerID)) {
                return customer;
            }
        }
        return null;
    }

    public List<RentalItem> getRentalItems() {
        return rentalItems;
    }

    public List<Customer> getCustomers() {
        return customers;
    }
}