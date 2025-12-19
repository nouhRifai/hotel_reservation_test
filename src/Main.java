import hotel.domain.RoomType;
import hotel.service.HotelService;

void main() {
    HotelService hotelService = new HotelService();
    hotelService.setRoom(1, RoomType.STANDARD_SUITE, 1000);
    hotelService.setRoom(2, RoomType.JUNIOR_SUITE, 2000);
    hotelService.setRoom(3, RoomType.MASTER_SUITE, 3000);
    hotelService.setUser(1, 5000);
    hotelService.setUser(2,10000);
    tryBooking(hotelService, 1, 2, Date.from(LocalDate.of(2026,6, 30).atStartOfDay(ZoneId.systemDefault()).toInstant()), Date.from(LocalDate.of(2026,7, 7).atStartOfDay(ZoneId.systemDefault()).toInstant()));
    tryBooking(hotelService, 1, 2, Date.from(LocalDate.of(2026,7, 7).atStartOfDay(ZoneId.systemDefault()).toInstant()), Date.from(LocalDate.of(2026,6, 30).atStartOfDay(ZoneId.systemDefault()).toInstant()));
    tryBooking(hotelService, 1, 1, Date.from(LocalDate.of(2026,7, 7).atStartOfDay(ZoneId.systemDefault()).toInstant()), Date.from(LocalDate.of(2026,7, 8).atStartOfDay(ZoneId.systemDefault()).toInstant()));
    tryBooking(hotelService, 2, 1, Date.from(LocalDate.of(2026,7, 7).atStartOfDay(ZoneId.systemDefault()).toInstant()), Date.from(LocalDate.of(2026,7, 9).atStartOfDay(ZoneId.systemDefault()).toInstant()));
    tryBooking(hotelService, 2, 3, Date.from(LocalDate.of(2026,7, 7).atStartOfDay(ZoneId.systemDefault()).toInstant()), Date.from(LocalDate.of(2026,7, 8).atStartOfDay(ZoneId.systemDefault()).toInstant()));
    hotelService.setRoom(1, RoomType.MASTER_SUITE, 10000);
    hotelService.printAll();
    hotelService.printAllUsers();
}

void tryBooking(HotelService hotelService, int userId, int roomNumber, Date checkIn, Date checkOut) {
    try {
        hotelService.bookRoom(userId, roomNumber, checkIn, checkOut);
    } catch (RuntimeException e) {
        System.out.println("Booking Failed: " + e.getMessage() + " (User Id="+userId+", Room Number:"+roomNumber+", Check In= "+ checkIn.toInstant().atZone(ZoneId.systemDefault()).toLocalDate() +", Check Out= "+checkOut.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()+")");
    }
}