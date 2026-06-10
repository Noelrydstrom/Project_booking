package hotel.booking.system.exception;

public class RoomFullyBookedException extends RuntimeException {

    public RoomFullyBookedException(String message) {
        super(message);
    }
}
