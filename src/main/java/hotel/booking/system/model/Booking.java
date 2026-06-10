package hotel.booking.system.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Booking {

    private Long id;

    @NotBlank(message = "Guest name cannot be empty")
    private String guestName;

    private RoomType roomType;

    @Min(value = 1, message = "At least 1 guest required")
    private int numberOfGuests;

    private double totalPrice;

    public Booking() {
    }

    public Booking(Long id, String guestName, RoomType roomType,
                   int numberOfGuests, double totalPrice) {

        this.id = id;
        this.guestName = guestName;
        this.roomType = roomType;
        this.numberOfGuests = numberOfGuests;
        this.totalPrice = totalPrice;
    }

    public Long getId() {
        return id;
    }

    public String getGuestName() {
        return guestName;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
