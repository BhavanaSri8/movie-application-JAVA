package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        MovieBookingSystem system = new MovieBookingSystem();

        // ✅ Add Movies
        system.addMovie(new Movie(101, "Pushpa 2", "Hyderabad", 50, 200));
        system.addMovie(new Movie(102, "Salaar", "Bangalore", 40, 250));
        system.addMovie(new Movie(103, "KGF", "Hyderabad", 30, 180));
        system.addMovie(new Movie(104, "RRR", "Chennai", 20, 220));

        // ✅ Display Movies
        system.displayMovies();

        // ✅ Search by City
        system.searchByCity("Hyderabad");

        // ✅ Book Tickets
        system.bookTicket("Bhavana", 101, 2);
        system.bookTicket("Arjun", 103, 5);

        // ✅ Show Movies after Booking
//        system.displayMovies();

        // ✅ Display All Bookings
        system.displayBookings();
    }
}