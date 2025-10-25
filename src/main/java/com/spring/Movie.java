package com.spring;
class Movie extends RentalItem {
    private String director;
    private int duration; // en minutos
    private String ageRating;
    private String genre;

    public Movie(String itemName, String director, int duration, String ageRating, String genre) {
        super(itemName);
        this.director = director;
        this.duration = duration;
        this.ageRating = ageRating;
        this.genre = genre;
    }

    // Getters y Setters
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getAgeRating() {
        return ageRating;
    }

    public void setAgeRating(String ageRating) {
        this.ageRating = ageRating;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public void showDetails() {
        System.out.println("\n=== DETALLES DE LA PELÍCULA ===");
        System.out.println("ID: " + getItemID());
        System.out.println("Título: " + getItemName());
        System.out.println("Director: " + director);
        System.out.println("Duración: " + duration + " minutos");
        System.out.println("Clasificación: " + ageRating);
        System.out.println("Género: " + genre);
        System.out.println("Disponible: " + (isAvailable() ? "Sí" : "No"));
        System.out.println("================================\n");
    }
}