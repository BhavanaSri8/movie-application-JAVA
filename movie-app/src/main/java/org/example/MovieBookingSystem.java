package org.example;

import java.util.*;
import java.util.stream.Collectors;

class MovieBookingSystem {

    private List<Movie> movieList = new ArrayList<>();
    private List<Booking> bookingList = new ArrayList<>();

    // ✅ Add Movie
    public void addMovie(Movie movie) {
        movieList.add(movie);
    }

    // ✅ Display Movies
    public void displayMovies() {
        System.out.println("\n🎥 Available Movies:");
        movieList.forEach(System.out::println);
    }

    // ✅ Search Movies by City (Java 8 Stream)
    public void searchByCity(String city) {
        System.out.println("\nMovies in " + city + ":");

        movieList.stream()
                .filter(m -> m.getCity().equalsIgnoreCase(city))
                .forEach(System.out::println);
    }

    // ✅ Book Ticket
    public void bookTicket(String customerName, int movieId, int seats) {

        Optional<Movie> movieOpt = movieList.stream()
                .filter(m -> m.getMovieId() == movieId)
                .findFirst();

        if (movieOpt.isPresent()) {
            Movie movie = movieOpt.get();

            if (movie.getAvailableSeats() >= seats) {
                movie.bookSeats(seats);

                Booking booking = new Booking(customerName, movie, seats);
                bookingList.add(booking);

                System.out.println("\n✅ Booking Successful!");
            } else {
                System.out.println("\n❌ Not enough seats available!");
            }
        } else {
            System.out.println("\n❌ Movie not found!");
        }
    }

    // ✅ Display Bookings
    public void displayBookings() {
        System.out.println("\n📌 All Bookings:");
        bookingList.forEach(System.out::println);
    }
}
