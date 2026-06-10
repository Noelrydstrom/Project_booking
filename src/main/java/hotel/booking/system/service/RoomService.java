package hotel.booking.system.service;

import hotel.booking.system.model.Room;
import hotel.booking.system.model.RoomType;
import hotel.booking.system.repo.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAllRooms() {
        return roomRepository.getAllRooms();
    }

    public Room getRoomByType(RoomType roomType) {
        return roomRepository.getRoomByType(roomType);
    }
}
