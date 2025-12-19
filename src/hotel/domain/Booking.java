package hotel.domain;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.UUID;

public class Booking {
    private final UUID id = UUID.randomUUID();
    private final Date checkIn;
    private final Date checkOut;
    private final Instant createdAt;

    //User snapshot data
    private final int userId;
    private final int userBalanceAtBookingTime;

    //Reference to RoomVersion instead of Room
    //Since in real life, rooms changes are less compared to the number of bookings
    private final RoomVersion roomVersion;

    public Booking(Date checkIn, Date checkOut, int userId, int userBalanceAtBookingTime, RoomVersion roomVersion) {
        this.createdAt = Instant.now();
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.userId = userId;
        this.userBalanceAtBookingTime = userBalanceAtBookingTime;
        this.roomVersion = roomVersion;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public RoomVersion getRoomVersion() {
        return roomVersion;
    }

    private LocalDate dateToLocalDate(Date d) {
        return d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }


    public boolean overlaps(LocalDate in, LocalDate out) {
        return this.dateToLocalDate(checkIn).isBefore(out) && in.isBefore(this.dateToLocalDate(checkOut));
    }

    @Override
    public String toString() {
        return
                id +
                "\t||\t" + dateToLocalDate(checkIn) +
                "\t||\t" + dateToLocalDate(checkOut) +
                "\t||\t" + userId +
                "\t\t||\t" + userBalanceAtBookingTime +
                "\t\t\t||\t" + roomVersion.toString();
    }
}
