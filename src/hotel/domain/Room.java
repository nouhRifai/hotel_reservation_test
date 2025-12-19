package hotel.domain;

import java.time.Instant;
import java.util.UUID;

public class Room {

    private final int roomNumber;
    private RoomType roomType;
    private int roomPricePerNight;
    private final Instant createdAt;
    private Instant updatedAt;
    private UUID currentVersionId;

    public Room(int roomNumber, RoomType roomType, int roomPricePerNight, UUID currentVersionId) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.roomPricePerNight = roomPricePerNight;
        this.currentVersionId = currentVersionId;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCurrentVersionId(UUID currentVersionId) {
        this.currentVersionId = currentVersionId;
        setUpdatedAt();
    }

    public UUID getCurrentVersionId() {
        return currentVersionId;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public void setRoomPricePerNight(int roomPricePerNight) {
        this.roomPricePerNight = roomPricePerNight;
    }

    public void setUpdatedAt() {
        this.updatedAt = Instant.now();
    }

    @Override
    public String toString() {
        return  roomNumber + "\t\t\t||\t" + roomType + "\t||\t" + roomPricePerNight;
    }
}
