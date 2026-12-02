package parking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ParkingSlotTest {

    private LocalDateTime time(int hour) {
        return LocalDateTime.of(2026, 10, 2, hour, 0);
    }

    private Booking booking(
            ParkingSlot slot,
            int startHour,
            int endHour
    ) {
        return new Booking(
                1,
                null,
                slot,
                time(startHour),
                time(endHour),
                20.0
        );
    }

    @Test
    void constructorTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        assertEquals("S1", slot.getSlotId());
        assertEquals(ParkingSlotType.REGULAR, slot.getSlotType());
        assertTrue(slot.isActive());
        assertNotNull(slot.getWallet());
        assertTrue(slot.getBookings().isEmpty());
    }

    @Test
    void emptySlotTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        assertTrue(slot.isAvailable(time(10), time(12)));
    }

    @Test
    void overlappingBookingTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 10, 12));

        assertFalse(
                slot.isAvailable(time(11), time(13))
        );
    }

    @Test
    void insideBookingTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 10, 12));

        assertFalse(
                slot.isAvailable(time(11), time(11))
        );
    }

    @Test
    void containingBookingTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 11, 12));

        assertFalse(
                slot.isAvailable(time(10), time(13))
        );
    }

    @Test
    void sameTimeTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 10, 12));

        assertFalse(
                slot.isAvailable(time(10), time(12))
        );
    }

    @Test
    void freeBeforeBookingTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 13, 15));

        assertTrue(
                slot.isAvailable(time(10), time(12))
        );
    }

    @Test
    void freeAfterBookingTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 10, 12));

        assertTrue(
                slot.isAvailable(time(13), time(15))
        );
    }

    @Test
    void boundaryTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 10, 12));

        assertTrue(
                slot.isAvailable(time(12), time(14))
        );
    }

    @Test
    void multipleBookingsTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 8, 9));
        slot.getBookings().add(booking(slot, 12, 14));

        assertFalse(
                slot.isAvailable(time(13), time(15))
        );
    }

    @Test
    void inactiveSlotTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.deactivate();

        assertFalse(
                slot.isCompatible(
                        VehicleType.CAR,
                        time(10),
                        time(12)
                )
        );
    }

    @Test
    void motorcycleCompatibilityTest() {
        assertTrue(
                new ParkingSlot("C1", ParkingSlotType.COMPACT)
                        .isCompatible(
                                VehicleType.MOTORCYCLE,
                                time(10),
                                time(12)
                        )
        );

        assertTrue(
                new ParkingSlot("R1", ParkingSlotType.REGULAR)
                        .isCompatible(
                                VehicleType.MOTORCYCLE,
                                time(10),
                                time(12)
                        )
        );

        assertTrue(
                new ParkingSlot("L1", ParkingSlotType.LARGE)
                        .isCompatible(
                                VehicleType.MOTORCYCLE,
                                time(10),
                                time(12)
                        )
        );
    }

    @Test
    void motorcycleWrongSlotTest() {
        ParkingSlot slot =
                new ParkingSlot("H1", ParkingSlotType.HANDICAPPED);

        assertFalse(
                slot.isCompatible(
                        VehicleType.MOTORCYCLE,
                        time(10),
                        time(12)
                )
        );
    }

    @Test
    void carCompatibilityTest() {
        assertTrue(
                new ParkingSlot("R1", ParkingSlotType.REGULAR)
                        .isCompatible(
                                VehicleType.CAR,
                                time(10),
                                time(12)
                        )
        );

        assertTrue(
                new ParkingSlot("L1", ParkingSlotType.LARGE)
                        .isCompatible(
                                VehicleType.CAR,
                                time(10),
                                time(12)
                        )
        );
    }

    @Test
    void carWrongSlotTest() {
        assertFalse(
                new ParkingSlot("C1", ParkingSlotType.COMPACT)
                        .isCompatible(
                                VehicleType.CAR,
                                time(10),
                                time(12)
                        )
        );

        assertFalse(
                new ParkingSlot("H1", ParkingSlotType.HANDICAPPED)
                        .isCompatible(
                                VehicleType.CAR,
                                time(10),
                                time(12)
                        )
        );
    }

    @Test
    void busCompatibilityTest() {
        assertTrue(
                new ParkingSlot("L1", ParkingSlotType.LARGE)
                        .isCompatible(
                                VehicleType.BUS,
                                time(10),
                                time(12)
                        )
        );

        assertFalse(
                new ParkingSlot("R1", ParkingSlotType.REGULAR)
                        .isCompatible(
                                VehicleType.BUS,
                                time(10),
                                time(12)
                        )
        );
    }

    @Test
    void bicycleCompatibilityTest() {
        assertTrue(
                new ParkingSlot("C1", ParkingSlotType.COMPACT)
                        .isCompatible(
                                VehicleType.BICYCLE,
                                time(10),
                                time(12)
                        )
        );

        assertTrue(
                new ParkingSlot("R1", ParkingSlotType.REGULAR)
                        .isCompatible(
                                VehicleType.BICYCLE,
                                time(10),
                                time(12)
                        )
        );

        assertTrue(
                new ParkingSlot("L1", ParkingSlotType.LARGE)
                        .isCompatible(
                                VehicleType.BICYCLE,
                                time(10),
                                time(12)
                        )
        );

        assertTrue(
                new ParkingSlot("H1", ParkingSlotType.HANDICAPPED)
                        .isCompatible(
                                VehicleType.BICYCLE,
                                time(10),
                                time(12)
                        )
        );
    }

    @Test
    void microcarCompatibilityTest() {
        assertTrue(
                new ParkingSlot("C1", ParkingSlotType.COMPACT)
                        .isCompatible(
                                VehicleType.MICROCAR,
                                time(10),
                                time(12)
                        )
        );

        assertTrue(
                new ParkingSlot("R1", ParkingSlotType.REGULAR)
                        .isCompatible(
                                VehicleType.MICROCAR,
                                time(10),
                                time(12)
                        )
        );
    }

    @Test
    void microcarWrongSlotTest() {
        assertFalse(
                new ParkingSlot("L1", ParkingSlotType.LARGE)
                        .isCompatible(
                                VehicleType.MICROCAR,
                                time(10),
                                time(12)
                        )
        );

        assertFalse(
                new ParkingSlot("H1", ParkingSlotType.HANDICAPPED)
                        .isCompatible(
                                VehicleType.MICROCAR,
                                time(10),
                                time(12)
                        )
        );
    }

    @Test
    void unavailableSlotTest() {
        ParkingSlot slot =
                new ParkingSlot("R1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 10, 12));

        assertFalse(
                slot.isCompatible(
                        VehicleType.CAR,
                        time(11),
                        time(13)
                )
        );
    }

    @Test
    void activateTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.deactivate();
        assertFalse(slot.isActive());

        slot.activate();

        assertTrue(slot.isActive());
    }

    @Test
    void deactivateTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        assertTrue(slot.isActive());

        slot.deactivate();

        assertFalse(slot.isActive());
    }

    @Test
    void walletTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        assertNotNull(slot.getWallet());
        assertEquals(0.0, slot.getBalance());

        slot.getWallet().addFunds(50);

        assertEquals(50.0, slot.getBalance());
    }

    @Test
    void bookingsTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        Booking booking = booking(slot, 10, 12);

        slot.getBookings().add(booking);

        assertEquals(1, slot.getBookings().size());
        assertSame(booking, slot.getBookings().get(0));
    }

    @Test
    void reactivateTest() {
        ParkingSlot slot =
                new ParkingSlot("S1", ParkingSlotType.REGULAR);

        slot.deactivate();

        assertFalse(
                slot.isCompatible(
                        VehicleType.CAR,
                        time(10),
                        time(12)
                )
        );

        slot.activate();

        assertTrue(
                slot.isCompatible(
                        VehicleType.CAR,
                        time(10),
                        time(12)
                )
        );
    }

    @Test
    void motorcycleUnavailableTest() {
        ParkingSlot slot =
                new ParkingSlot("R1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 10, 12));

        assertFalse(
                slot.isCompatible(
                        VehicleType.MOTORCYCLE,
                        time(11),
                        time(13)
                )
        );
    }

    @Test
    void busUnavailableTest() {
        ParkingSlot slot =
                new ParkingSlot("L1", ParkingSlotType.LARGE);

        slot.getBookings().add(booking(slot, 10, 12));

        assertFalse(
                slot.isCompatible(
                        VehicleType.BUS,
                        time(11),
                        time(13)
                )
        );
    }

    @Test
    void bicycleUnavailableTest() {
        ParkingSlot slot =
                new ParkingSlot("H1", ParkingSlotType.HANDICAPPED);

        slot.getBookings().add(booking(slot, 10, 12));

        assertFalse(
                slot.isCompatible(
                        VehicleType.BICYCLE,
                        time(11),
                        time(13)
                )
        );
    }

    @Test
    void microcarUnavailableTest() {
        ParkingSlot slot =
                new ParkingSlot("R1", ParkingSlotType.REGULAR);

        slot.getBookings().add(booking(slot, 10, 12));

        assertFalse(
                slot.isCompatible(
                        VehicleType.MICROCAR,
                        time(11),
                        time(13)
                )
        );
    }
}