package hotel.domain;

import java.time.Instant;
import java.util.UUID;

public class RoomVersion {
    private final UUID id = UUID.randomUUID();
    int roomNumber;
    RoomType roomType;
    int roomPricePerNight;
    Instant validFrom;
    Instant validUntil;

    public RoomVersion(int roomNumber, RoomType roomType, int roomPricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.roomPricePerNight = roomPricePerNight;
        this.validFrom = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getRoomPricePerNight() {
        return roomPricePerNight;
    }


    public void setValidUntil() {
        this.validUntil = Instant.now();
    }

    @Override
    public String toString() {
        return roomNumber + "\t\t\t||\t" + roomType + "\t||\t" + roomPricePerNight;
    }
}
