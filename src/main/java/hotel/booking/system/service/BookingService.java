package hotel.booking.system.service;

import hotel.booking.system.exception.BookingNotFoundException;
import hotel.booking.system.exception.GuestCapacityException;
import hotel.booking.system.exception.RoomFullyBookedException;
import hotel.booking.system.model.Booking;
import hotel.booking.system.model.Room;
import hotel.booking.system.repo.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomService roomService;

    private Long bookingId = 1L;

    public BookingService(BookingRepository bookingRepository,
                          RoomService roomService) {

        this.bookingRepository = bookingRepository;
        this.roomService = roomService;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.getAllBookings();
    }

    public Booking createBooking(Booking booking) {

        Room room = roomService.getRoomByType(booking.getRoomType());

        if (room.getAvailableRooms() <= 0) {
            throw new RoomFullyBookedException(
                    "This room type is fully booked");
        }

        if (booking.getNumberOfGuests() > room.getMaxGuests()) {
            throw new GuestCapacityException(
                    "Too many guests for selected room");
        }

        booking.setId(bookingId++);

        booking.setTotalPrice(room.getPrice());

        room.setAvailableRooms(room.getAvailableRooms() - 1);

        bookingRepository.saveBooking(booking);

        return booking;
    }

    public void deleteBooking(Long id) {

        Booking booking = bookingRepository.findById(id);

        if (booking == null) {
            throw new BookingNotFoundException(
                    "Booking with id " + id + " not found");
        }

        Room room = roomService.getRoomByType(
                booking.getRoomType());

        room.setAvailableRooms(
                room.getAvailableRooms() + 1);

        bookingRepository.deleteBooking(booking);
    }
}
