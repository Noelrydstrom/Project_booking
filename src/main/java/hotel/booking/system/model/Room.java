package hotel.booking.system.model;

public class Room {

    private RoomType roomType;
    private int availableRooms;
    private int maxGuests;
    private double price;

    public Room(RoomType roomType, int availableRooms, int maxGuests, double price) {
        this.roomType = roomType;
        this.availableRooms = availableRooms;
        this.maxGuests = maxGuests;
        this.price = price;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public int getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(int availableRooms) {
        this.availableRooms = availableRooms;
    }

    public int getMaxGuests() {
        return maxGuests;
    }

    public double getPrice() {
        return price;
    }
}
