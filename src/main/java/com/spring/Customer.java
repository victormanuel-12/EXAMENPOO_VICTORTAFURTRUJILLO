package com.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
class Customer {
    private String customerName;
    private UUID customerID;
    private List<Movie> rentedMovies;

    public Customer(String customerName) {
        this.customerName = customerName;
        this.customerID = UUID.randomUUID();
        this.rentedMovies = new ArrayList<>();
    }

    // Getters y Setters
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public UUID getCustomerID() {
        return customerID;
    }

    public List<Movie> getRentedMovies() {
        return rentedMovies;
    }

    public void addRentedMovie(Movie movie) {
        this.rentedMovies.add(movie);
    }

    public void removeRentedMovie(Movie movie) {
        this.rentedMovies.remove(movie);
    }

    public void showCustomerDetails() {
        System.out.println("\n=== DETALLES DEL CLIENTE ===");
        System.out.println("ID: " + customerID);
        System.out.println("Nombre: " + customerName);
        System.out.println("Películas rentadas: " + rentedMovies.size());
        if (!rentedMovies.isEmpty()) {
            System.out.println("\nPelículas en posesión:");
            for (Movie movie : rentedMovies) {
                System.out.println("  - " + movie.getItemName() + " (ID: " + movie.getItemID() + ")");
            }
        }
        System.out.println("============================\n");
    }
}