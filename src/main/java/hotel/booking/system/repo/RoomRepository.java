package hotel.booking.system.repo;

import hotel.booking.system.model.Room;
import hotel.booking.system.model.RoomType;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class RoomRepository {

    private final List<Room> rooms = new ArrayList<>();

    public RoomRepository() {

        rooms.add(new Room(RoomType.ENKELRUM, 10, 1, 500));
        rooms.add(new Room(RoomType.DUBBELRUM, 7, 2, 1000));
        rooms.add(new Room(RoomType.SVIT, 3, 3, 2000));
    }

    public List<Room> getAllRooms() {
        return rooms;
    }

    public Room getRoomByType(RoomType roomType) {

        return rooms.stream()
                .filter(room -> room.getRoomType() == roomType)
                .findFirst()
                .orElse(null);
    }
}
