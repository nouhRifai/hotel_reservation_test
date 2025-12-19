package hotel.service;

import hotel.domain.Room;
import hotel.domain.RoomType;
import hotel.domain.RoomVersion;
import hotel.exception.InvalidInputException;
import hotel.exception.NotFoundException;

import java.util.ArrayList;
import java.util.UUID;


public class RoomService {
    private final ArrayList<Room> rooms;
    private final ArrayList<RoomVersion> roomVersions;

    public RoomService(ArrayList<Room> rooms, ArrayList<RoomVersion> versions) {
        this.rooms = rooms;
        this.roomVersions = versions;
    }

    public void setRoom(int roomNumber, RoomType type, int roomPricePerNight) {
        if (roomNumber <= 0) throw new InvalidInputException("Room Number ("+roomNumber+") must be > 0");
        if (type == null) throw new InvalidInputException("Type cannot be null");
        if (roomPricePerNight <= 0) throw new InvalidInputException("Room Price Per Night ("+roomPricePerNight+") must be > 0");

        Room room = findRoom(roomNumber);

        RoomVersion newVersion = new RoomVersion(roomNumber, type, roomPricePerNight);
        roomVersions.add(newVersion);

        if (room == null) {
            rooms.add(new Room(roomNumber, type, roomPricePerNight, newVersion.getId()));
        } else {
            getRoomVersionById(room.getCurrentVersionId()).setValidUntil();
            room.setRoomType(type);
            room.setRoomPricePerNight(roomPricePerNight);
            room.setCurrentVersionId(newVersion.getId());
        }
    }

    Room findRoom(int roomNumber) {
        for (Room r : rooms) if (r.getRoomNumber() == roomNumber) return r;
        return null;
    }

    public RoomVersion getCurrentRoomVersion(int roomNumber) {
        Room room = requireRoom(roomNumber);
        return getRoomVersionById(room.getCurrentVersionId());
    }

    public RoomVersion getRoomVersionById(UUID id) {
        for (RoomVersion roomVersion : roomVersions) {
            if (roomVersion.getId().equals(id)) return roomVersion;
        }
        throw new NotFoundException("Room Version Id not found: " + id);
    }

    public Room requireRoom(int roomNumber) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) return r;
        }
        throw new NotFoundException("Room Number not found: " + roomNumber);
    }

}

