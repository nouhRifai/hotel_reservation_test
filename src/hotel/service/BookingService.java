package hotel.service;

import hotel.domain.*;
import hotel.exception.*;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;


public class BookingService {
    private final ArrayList<Booking> bookings;
    private final RoomService roomService;
    private final UserService userService;

    public BookingService(ArrayList<Booking> bookings, RoomService roomService, UserService userService) {
        this.bookings = bookings;
        this.roomService = roomService;
        this.userService = userService;

    }

    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
        LocalDate in = toLocalDate(checkIn);
        LocalDate out = toLocalDate(checkOut);
        if (!in.isBefore(out)) throw new InvalidInputException("checkIn ("+checkIn.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()+") must be before checkOut ("+checkOut+")");

        User user = this.userService.requireUser(userId);
        this.roomService.requireRoom(roomNumber);

        RoomVersion versionAtBooking = roomService.getCurrentRoomVersion(roomNumber);

        int nights = (int) ChronoUnit.DAYS.between(in, out);
        int totalCost = nights * versionAtBooking.getRoomPricePerNight();

        if (user.getBalance() < totalCost)
            throw new InsufficientBalanceException("insufficient balance. (balance="+user.getBalance()+" , totalCost="+totalCost+")");

        if (!isRoomFree(roomNumber, in, out))
            throw new RoomUnavailableException("room unavailable");

        bookings.add(new Booking(
                checkIn,
                checkOut,
                user.getUserId(),
                user.getBalance(),
                versionAtBooking
        ));

        user.setBalance(user.getBalance() - totalCost);
    }

    private boolean isRoomFree(int roomNumber, LocalDate in, LocalDate out) {
        for (Booking b : bookings) {
            RoomVersion roomVersion = b.getRoomVersion();
            if (roomVersion != null && roomVersion.getRoomNumber() == roomNumber && b.overlaps(in, out)) return false;
        }
        return true;
    }

    private static LocalDate toLocalDate(Date d) {
        return d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }
}
