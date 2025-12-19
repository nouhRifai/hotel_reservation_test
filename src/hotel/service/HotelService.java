package hotel.service;

import hotel.domain.*;

import java.util.ArrayList;
import java.util.Date;

public class HotelService {
    private final ArrayList<Room> rooms = new ArrayList<>();
    private final ArrayList<User> users = new ArrayList<>();
    private final ArrayList<Booking> bookings = new ArrayList<>();
    private final ArrayList<RoomVersion> roomVersions = new ArrayList<>();

    private final RoomService roomService = new RoomService(rooms, roomVersions);
    private final UserService userService = new UserService(users);
    private final BookingService bookingService = new BookingService(bookings, roomService, userService);
    private final PrintService printer = new PrintService(users, rooms, bookings);

    public void setRoom(int roomNumber, RoomType type, int pricePerNight) {
        roomService.setRoom(roomNumber, type, pricePerNight);
    }

    public void setUser(int userId, int balance) {
        userService.setUser(userId, balance);
    }

    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
        bookingService.bookRoom(userId, roomNumber, checkIn, checkOut);
    }

    public void printAll() {
        printer.printAll();
    }

    public void printAllUsers() {
        printer.printAllUsers();
    }

}