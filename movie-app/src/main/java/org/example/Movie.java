package org.example;
import java.util.*;

class Movie {
    private int movieId;
    private String movieName;
    private String city;
    private int availableSeats;
    private double ticketPrice;

    public Movie(int movieId, String movieName, String city,
                 int availableSeats, double ticketPrice) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.city = city;
        this.availableSeats = availableSeats;
        this.ticketPrice = ticketPrice;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getCity() {
        return city;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void bookSeats(int seats) {
        this.availableSeats -= seats;
    }

    @Override
    public String toString() {
        return "Movie ID: " + movieId +
                ", Name: " + movieName +
                ", City: " + city +
                ", Seats: " + availableSeats +
                ", Price: ₹" + ticketPrice;
    }
}
