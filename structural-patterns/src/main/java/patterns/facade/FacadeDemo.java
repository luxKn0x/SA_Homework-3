package main.java.patterns.facade;

class RoomBooking {
    void bookRoom(String roomDetails) {
        System.out.println("Room booked: " + roomDetails);
    }
}

class FlightBooking {
    void bookFlight(String flightDetails) {
        System.out.println("Flight booked: " + flightDetails);
    }
}

class BookingFacade {
    private final RoomBooking roomBooking = new RoomBooking();
    private final FlightBooking flightBooking = new FlightBooking();

    public void bookCompleteTrip(String roomDetails, String flightDetails) {
        roomBooking.bookRoom(roomDetails);
        flightBooking.bookFlight(flightDetails);
    }
}

public class FacadeDemo {
    public static void main(String[] args) {
        BookingFacade facade = new BookingFacade();

        facade.bookCompleteTrip(
                "Room 502, Hilton London, 2 nights",
                "Flight BA123, London Heathrow, 10:00 AM"
        );
    }
}
