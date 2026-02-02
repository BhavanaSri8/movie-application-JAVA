package org.example;

class Booking {
    private String customerName;
    private Movie movie;
    private int seatsBooked;

    public Booking(String customerName, Movie movie, int seatsBooked) {
        this.customerName = customerName;
        this.movie = movie;
        this.seatsBooked = seatsBooked;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
                " booked " + seatsBooked +
                " tickets for " + movie;
    }
}

