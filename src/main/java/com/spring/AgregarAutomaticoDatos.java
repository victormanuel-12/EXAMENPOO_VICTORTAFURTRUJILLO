package com.spring;

class AgregarAutomaticoDatos {

    public void cargarDatos(MovieRentalSystem system) {
        // Crear películas de ejemplo
        Movie movie1 = new Movie("El Padrino", "Francis Ford Coppola", 175, "R", "Drama/Crimen");
        Movie movie2 = new Movie("Inception", "Christopher Nolan", 148, "PG-13", "Ciencia Ficción");
        Movie movie3 = new Movie("Toy Story", "John Lasseter", 81, "G", "Animación");
        Movie movie4 = new Movie("The Dark Knight", "Christopher Nolan", 152, "PG-13", "Acción");
        Movie movie5 = new Movie("Pulp Fiction", "Quentin Tarantino", 154, "R", "Crimen");

        system.addItem(movie1);
        system.addItem(movie2);
        system.addItem(movie3);
        system.addItem(movie4);
        system.addItem(movie5);

        // Crear clientes de ejemplo
        Customer customer1 = new Customer("Juan Perez");
        Customer customer2 = new Customer("María Gonzalez");
        Customer customer3 = new Customer("Carlos Lopez");

        system.registerCustomer(customer1);
        system.registerCustomer(customer2);
        system.registerCustomer(customer3);

        System.out.println("\n✓ Sistema inicializado con datos de ejemplo\n");
    }
}