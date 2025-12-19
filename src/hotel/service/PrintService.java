package hotel.service;

import hotel.domain.*;

import java.util.ArrayList;
import java.util.Comparator;

public class PrintService {

    private final ArrayList<User> users;
    private final ArrayList<Room> rooms;
    private final ArrayList<Booking> bookings;

    public PrintService(ArrayList<User> users, ArrayList<Room> rooms, ArrayList<Booking> bookings) {
        this.users = users;
        this.rooms = rooms;
        this.bookings = bookings;
    }

    public void printAll() {
        System.out.println("---- ROOMS ----");
        System.out.println(
                "Room Number" + "\t||\t" +
                "Type" + "\t\t\t||\t" +
                "Price Per Night"
        );
        rooms.stream()
                .sorted(Comparator.comparing(Room::getCreatedAt).reversed())
                .forEach(System.out::println);


        System.out.println("---- BOOKINGS ----");
        System.out.println(
            "Booking ID" + "\t\t\t\t\t\t\t\t||\t" +
            "Check In" + "\t||\t" +
            "Check Out" + "\t||\t" +
            "User ID" + "\t||\t" +
            "User Balance" + "\t||\t" +
            "Room Number" + "\t||\t" +
            "Room Type" + "\t\t||\t" +
            "Room Price Per Night"
        );
        bookings.stream()
                .sorted(Comparator.comparing(Booking::getCreatedAt).reversed())
                .forEach(System.out::println);
    }

    public void printAllUsers() {
        System.out.println("---- USERS ----");
        System.out.println(
            "User ID" + "\t||\t" +
            "User Balance"
        );
        users.stream()
                .sorted(Comparator.comparing(User::getCreatedAt).reversed())
                .forEach(System.out::println);
    }

}
