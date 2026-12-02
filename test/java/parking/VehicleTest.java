package parking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class VehicleTest {

    @Test
    void vehicleId() {
        Wallet wallet = new Wallet(100.0);
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, wallet);

        assertEquals(101, vehicle.getVehicleId());
    }

    @Test
    void vehicleType() {
        Wallet wallet = new Wallet(100.0);
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, wallet);

        assertEquals(VehicleType.CAR, vehicle.getVehicleType());
    }

    @Test
    void vehicleWallet() {
        Wallet wallet = new Wallet(100.0);
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, wallet);

        assertEquals(wallet, vehicle.getWallet());
    }

    @Test
    void vehicleBalance() {
        Wallet wallet = new Wallet(100.0);
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, wallet);

        assertEquals(100.0, vehicle.getBalance());
    }

    @Test
    void initialBalance() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);

        assertEquals(500.0, vehicle.getBalance());
    }

    @Test
    void walletBalance() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, 500.0);

        assertEquals(500.0, vehicle.getWallet().getBalance());
    }

    @Test
    void vehicleString() {
        Wallet wallet = new Wallet(100.0);
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, wallet);

        assertEquals(
                "Vehicle{vehicleId=101, vehicleType=CAR, walletBalance=100.0}",
                vehicle.toString()
        );
    }

    @Test
    void nullWallet() {
        Vehicle vehicle = new Vehicle(101, VehicleType.CAR, null);

        assertThrows(
                NullPointerException.class,
                vehicle::getBalance
        );
    }

    @Test
    void negativeBalance() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Vehicle(101, VehicleType.CAR, -100.0)
        );
    }

}