package hotel.booking.system.repo;

import hotel.booking.system.model.Booking;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookingRepository {

    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public void saveBooking(Booking booking) {
        bookings.add(booking);
    }

    public Booking findById(Long id) {
        return bookings.stream()
                .filter(booking -> booking.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void deleteBooking(Booking booking) {
        bookings.remove(booking);
    }
}
