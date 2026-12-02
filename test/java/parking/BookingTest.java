package parking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class BookingTest {

    @Test
    void id() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        assertEquals(1, booking.getBookingId());
    }

    @Test
    void vehicle() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        assertSame(vehicle, booking.getVehicle());
    }

    @Test
    void slot() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        assertSame(slot, booking.getParkingSlot());
    }

    @Test
    void startTime() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        assertEquals(start, booking.getStartTime());
    }

    @Test
    void endTime() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        assertEquals(end, booking.getEndTime());
    }

    @Test
    void amount() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        assertEquals(20.0, booking.getAmount());
    }

    @Test
    void active() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        assertEquals(BookingStatus.ACTIVE, booking.getBookingStatus());
    }

    @Test
    void complete() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        booking.completeBooking();

        assertEquals(BookingStatus.COMPLETED, booking.getBookingStatus());
    }

    @Test
    void cancel() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        booking.cancelBooking();

        assertEquals(BookingStatus.CANCELLED, booking.getBookingStatus());
    }

    @Test
    void bookingString() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);
        ParkingSlot slot = new ParkingSlot("A1", ParkingSlotType.REGULAR);

        LocalDateTime start = LocalDateTime.of(2026, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 10, 1, 12, 0);

        Booking booking = new Booking(
                1, vehicle, slot, start, end, 20.0
        );

        assertEquals(
                "Booking{" +
                        "bookingId=1, " +
                        "vehicle=" + vehicle + ", " +
                        "parkingSlot=" + slot + ", " +
                        "startTime=" + start + ", " +
                        "endTime=" + end + ", " +
                        "amount=20.0, " +
                        "bookingStatus=ACTIVE" +
                        '}',
                booking.toString()
        );
    }
}