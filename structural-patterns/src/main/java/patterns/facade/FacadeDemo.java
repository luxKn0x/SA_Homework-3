class RoomBooking {
    void bookRoom(String details) {
        System.out.println("Room booked: " + details);
    }
}

class FlightBooking {
    void bookFlight(String details) {
        System.out.println("Flight booked: " + details);
    }
}

class BookingFacade {
    private final RoomBooking roomBooking = new RoomBooking();
    private final FlightBooking flightBooking = new FlightBooking();

    public void bookCompleteTrip(String details) {
        roomBooking.bookRoom(details);
        flightBooking.bookFlight(details);
    }
}

public class FacadeDemo {
    public static void main(String[] args) {
        BookingFacade facade = new BookingFacade();
        facade.bookCompleteTrip("Business Trip to London");
    }
}
