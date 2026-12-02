package parking;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class ParkingSystemTest {

    private ParkingSystem system;

    private LocalDateTime time(int hour) {
        return LocalDateTime.of(2026, 10, 2, hour, 0);
    }

    private Vehicle vehicle(int id, VehicleType type, double balance) {
        return new Vehicle(id, type, balance);
    }

    private ParkingSlot slot(String id, ParkingSlotType type) {
        return new ParkingSlot(id, type);
    }

    @BeforeEach
    void setUp() {
        system = ParkingSystem.getInstance();
        system.resetForTesting();
    }

    @Test
    void singletonTest() {
        assertSame(
                ParkingSystem.getInstance(),
                ParkingSystem.getInstance()
        );
    }

    @Test
    void resetTest() {
        system.addVehicle(vehicle(1, VehicleType.CAR, 100));
        system.addParkingSlot(slot("S1", ParkingSlotType.REGULAR));
        system.setPARKING_RATE_PER_HOUR(25);
        system.getSYSTEM_WALLET().addFunds(50);

        system.resetForTesting();

        assertTrue(system.getVehicles().isEmpty());
        assertTrue(system.getParkingSlots().isEmpty());
        assertTrue(system.getBookings().isEmpty());
        assertEquals(10.0, system.getPARKING_RATE_PER_HOUR());
        assertEquals(0.0, system.getBalance());
    }

    @Test
    void addVehicleTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);

        system.addVehicle(v);

        assertEquals(1, system.getVehicles().size());
        assertSame(v, system.getVehicles().get(0));
    }

    @Test
    void addSlotTest() {
        ParkingSlot s = slot("S1", ParkingSlotType.REGULAR);

        system.addParkingSlot(s);

        assertEquals(1, system.getParkingSlots().size());
        assertSame(s, system.getParkingSlots().get(0));
    }

    @Test
    void rateTest() {
        assertEquals(10.0, system.getPARKING_RATE_PER_HOUR());

        system.setPARKING_RATE_PER_HOUR(25);

        assertEquals(25.0, system.getPARKING_RATE_PER_HOUR());
    }

    @Test
    void walletTest() {
        assertNotNull(system.getSYSTEM_WALLET());
        assertEquals(0.0, system.getBalance());

        Wallet wallet = new Wallet(100);
        system.setSYSTEM_WALLET(wallet);

        assertSame(wallet, system.getSYSTEM_WALLET());
        assertEquals(100.0, system.getBalance());
    }

    @Test
    void setListsTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("S1", ParkingSlotType.REGULAR);
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        ArrayList<ParkingSlot> slots = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        vehicles.add(v);
        slots.add(s);

        system.setVehicles(vehicles);
        system.setParkingSlots(slots);
        system.setBookings(bookings);

        assertSame(vehicles, system.getVehicles());
        assertSame(slots, system.getParkingSlots());
        assertSame(bookings, system.getBookings());
    }

    @Test
    void availableSlotTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        system.addParkingSlot(s);

        var result = system.getAvailableParkingSlots(
                v, time(10), time(12)
        );

        assertEquals(1, result.size());
        assertSame(s, result.get(0));
    }

    @Test
    void incompatibleSlotTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("C1", ParkingSlotType.COMPACT);

        system.addParkingSlot(s);

        var result = system.getAvailableParkingSlots(
                v, time(10), time(12)
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void inactiveSlotTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        s.deactivate();
        system.addParkingSlot(s);

        var result = system.getAvailableParkingSlots(
                v, time(10), time(12)
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void manySlotsTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);

        ParkingSlot r = slot("R1", ParkingSlotType.REGULAR);
        ParkingSlot l = slot("L1", ParkingSlotType.LARGE);
        ParkingSlot c = slot("C1", ParkingSlotType.COMPACT);

        system.addParkingSlot(r);
        system.addParkingSlot(l);
        system.addParkingSlot(c);

        var result = system.getAvailableParkingSlots(
                v, time(10), time(12)
        );

        assertEquals(2, result.size());
        assertTrue(result.contains(r));
        assertTrue(result.contains(l));
        assertFalse(result.contains(c));
    }

    @Test
    void bookedSlotTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        system.book(v, s, time(10), time(12));

        var result = system.getAvailableParkingSlots(
                v, time(11), time(13)
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void bookTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        assertNotNull(b);
        assertEquals(BookingStatus.ACTIVE, b.getBookingStatus());
        assertEquals(1, system.getBookings().size());
        assertEquals(1, s.getBookings().size());
    }

    @Test
    void bookingIdTest() {
        Vehicle v1 = vehicle(1, VehicleType.CAR, 100);
        Vehicle v2 = vehicle(2, VehicleType.CAR, 100);

        ParkingSlot s1 = slot("R1", ParkingSlotType.REGULAR);
        ParkingSlot s2 = slot("R2", ParkingSlotType.REGULAR);

        Booking b1 = system.book(
                v1, s1, time(10), time(12)
        );

        Booking b2 = system.book(
                v2, s2, time(13), time(15)
        );

        assertEquals(1, b1.getBookingId());
        assertEquals(2, b2.getBookingId());
    }

    @Test
    void badTimeTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        assertThrows(
                IllegalBookingTimeException.class,
                () -> system.book(
                        v, s, time(12), time(10)
                )
        );

        assertTrue(system.getBookings().isEmpty());
    }

    @Test
    void sameTimeTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        assertThrows(
                IllegalBookingTimeException.class,
                () -> system.book(
                        v, s, time(10), time(10)
                )
        );
    }

    @Test
    void wrongSlotTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("C1", ParkingSlotType.COMPACT);

        assertThrows(
                IllegalArgumentException.class,
                () -> system.book(
                        v, s, time(10), time(12)
                )
        );

        assertTrue(system.getBookings().isEmpty());
    }

    @Test
    void inactiveBookingTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        s.deactivate();

        assertThrows(
                IllegalArgumentException.class,
                () -> system.book(
                        v, s, time(10), time(12)
                )
        );
    }

    @Test
    void occupiedSlotTest() {
        Vehicle v1 = vehicle(1, VehicleType.CAR, 100);
        Vehicle v2 = vehicle(2, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        system.book(v1, s, time(10), time(12));

        assertThrows(
                IllegalArgumentException.class,
                () -> system.book(
                        v2, s, time(11), time(13)
                )
        );

        assertEquals(1, system.getBookings().size());
    }

    @Test
    void carPriceTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        assertEquals(20.0, b.getAmount());
    }

    @Test
    void bicyclePriceTest() {
        Vehicle v = vehicle(1, VehicleType.BICYCLE, 100);
        ParkingSlot s = slot("C1", ParkingSlotType.COMPACT);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        assertEquals(3.2, b.getAmount());
    }

    @Test
    void motorcyclePriceTest() {
        Vehicle v = vehicle(1, VehicleType.MOTORCYCLE, 100);
        ParkingSlot s = slot("L1", ParkingSlotType.LARGE);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        assertEquals(15.0, b.getAmount());
    }

    @Test
    void otherPriceTest() {
        Vehicle v1 = vehicle(1, VehicleType.MICROCAR, 100);
        ParkingSlot s1 = slot("C1", ParkingSlotType.COMPACT);

        Booking b1 = system.book(
                v1, s1, time(10), time(12)
        );

        assertEquals(24.0, b1.getAmount());

        Vehicle v2 = vehicle(2, VehicleType.BUS, 100);
        ParkingSlot s2 = slot("L1", ParkingSlotType.LARGE);

        Booking b2 = system.book(
                v2, s2, time(13), time(15)
        );

        assertEquals(60.0, b2.getAmount());
    }

    @Test
    void paymentTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        assertEquals(20.0, b.getAmount());
        assertEquals(80.0, v.getBalance());
        assertEquals(20.0, system.getBalance());
    }

    @Test
    void lowBalanceTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 10);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        assertThrows(
                RuntimeException.class,
                () -> system.book(
                        v, s, time(10), time(12)
                )
        );

        assertTrue(system.getBookings().isEmpty());
        assertTrue(s.getBookings().isEmpty());
    }

    @Test
    void completeTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        system.completeBooking(b);

        assertEquals(BookingStatus.COMPLETED, b.getBookingStatus());
        assertEquals(16.0, s.getBalance());
        assertEquals(4.0, system.getBalance());
        assertEquals(80.0, v.getBalance());
    }

    @Test
    void cancelTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        system.cancelBooking(b);

        assertEquals(BookingStatus.CANCELLED, b.getBookingStatus());
        assertEquals(98.0, v.getBalance());
        assertEquals(2.0, system.getBalance());
        assertEquals(0.0, s.getBalance());
    }

    @Test
    void customRateTest() {
        system.setPARKING_RATE_PER_HOUR(20);

        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        assertEquals(40.0, b.getAmount());
    }

    @Test
    void resetAfterBookingTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        system.book(v, s, time(10), time(12));

        system.resetForTesting();

        assertTrue(system.getVehicles().isEmpty());
        assertTrue(system.getParkingSlots().isEmpty());
        assertTrue(system.getBookings().isEmpty());
        assertEquals(0.0, system.getBalance());
        assertEquals(10.0, system.getPARKING_RATE_PER_HOUR());
    }

    @Test
    void boundaryTest() {
        Vehicle v1 = vehicle(1, VehicleType.CAR, 100);
        Vehicle v2 = vehicle(2, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        system.book(v1, s, time(10), time(12));

        Booking b = system.book(
                v2, s, time(12), time(14)
        );

        assertNotNull(b);
        assertEquals(2, system.getBookings().size());
    }

    @Test
    void failedIdTest() {
        Vehicle poor = vehicle(1, VehicleType.CAR, 10);
        ParkingSlot s1 = slot("R1", ParkingSlotType.REGULAR);

        assertThrows(
                RuntimeException.class,
                () -> system.book(
                        poor, s1, time(10), time(12)
                )
        );

        Vehicle v = vehicle(2, VehicleType.CAR, 100);
        ParkingSlot s2 = slot("R2", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s2, time(12), time(14)
        );

        assertEquals(1, b.getBookingId());
    }

    @Test
    void cancelMakesSlotFreeTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        system.cancelBooking(b);

        assertTrue(s.isAvailable(time(10), time(12)));
    }

    @Test
    void reuseSlotTest() {
        Vehicle v1 = vehicle(1, VehicleType.CAR, 100);
        Vehicle v2 = vehicle(2, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b1 = system.book(
                v1, s, time(10), time(12)
        );

        system.cancelBooking(b1);

        Booking b2 = system.book(
                v2, s, time(10), time(12)
        );

        assertNotNull(b2);
        assertEquals(BookingStatus.ACTIVE, b2.getBookingStatus());
    }

    @Test
    void fractionPriceTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        LocalDateTime start =
                LocalDateTime.of(2026, 10, 2, 10, 30);

        LocalDateTime end =
                LocalDateTime.of(2026, 10, 2, 12, 0);

        Booking b = system.book(v, s, start, end);

        assertEquals(15.0, b.getAmount(), 0.000001);
    }

    @Test
    void completeTwiceTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        system.completeBooking(b);

        double slotBalance = s.getBalance();
        double systemBalance = system.getBalance();

        system.completeBooking(b);

        assertEquals(slotBalance, s.getBalance(), 0.000001);
        assertEquals(systemBalance, system.getBalance(), 0.000001);
    }

    @Test
    void cancelTwiceTest() {
        Vehicle v = vehicle(1, VehicleType.CAR, 100);
        ParkingSlot s = slot("R1", ParkingSlotType.REGULAR);

        Booking b = system.book(
                v, s, time(10), time(12)
        );

        system.cancelBooking(b);

        double vehicleBalance = v.getBalance();
        double systemBalance = system.getBalance();

        system.cancelBooking(b);

        assertEquals(
                vehicleBalance,
                v.getBalance(),
                0.000001
        );

        assertEquals(
                systemBalance,
                system.getBalance(),
                0.000001
        );
    }
}