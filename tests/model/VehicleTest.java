package model;

import model.vehicle.Vehicle;
import model.vehicle.VehicleType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    // ---------------------------
    // Tests sur l'enum VehicleType
    // ---------------------------

    @Test
    void testMotorcycleProperties() {
        VehicleType moto = VehicleType.MOTORCYCLE;
        assertEquals(1, moto.getRegularSpotsRequired());
        assertTrue(moto.canParkInRegularSpots());
        assertTrue(moto.canParkInSmallSpots());
        assertTrue(moto.canParkInLargeSpots());
    }

    @Test
    void testCarProperties() {
        VehicleType car = VehicleType.CAR;
        assertEquals(1, car.getRegularSpotsRequired());
        assertTrue(car.canParkInRegularSpots());
        assertFalse(car.canParkInSmallSpots());
        assertTrue(car.canParkInLargeSpots());
    }

    @Test
    void testVanProperties() {
        VehicleType van = VehicleType.VAN;
        assertEquals(3, van.getRegularSpotsRequired());
        assertTrue(van.canParkInRegularSpots());
        assertFalse(van.canParkInSmallSpots());
        assertTrue(van.canParkInLargeSpots());
    }

    // ---------------------------
    // Tests sur la classe Vehicle
    // ---------------------------

    @Test
    void testVehicleConstructorAndGetType() {
        Vehicle car = new Vehicle(VehicleType.CAR);
        assertEquals(VehicleType.CAR, car.getType());
    }

    @Test
    void testVehicleCanParkMethodsForMotorcycle() {
        Vehicle moto = new Vehicle(VehicleType.MOTORCYCLE);
        assertTrue(moto.canParkInRegularSpots());
        assertTrue(moto.canParkInSmallSpots());
        assertTrue(moto.canParkInLargeSpots());
        assertEquals(1, moto.getRegularSpotsRequired());
    }

    @Test
    void testVehicleCanParkMethodsForCar() {
        Vehicle car = new Vehicle(VehicleType.CAR);
        assertTrue(car.canParkInRegularSpots());
        assertFalse(car.canParkInSmallSpots());
        assertTrue(car.canParkInLargeSpots());
        assertEquals(1, car.getRegularSpotsRequired());
    }

    @Test
    void testVehicleCanParkMethodsForVan() {
        Vehicle van = new Vehicle(VehicleType.VAN);
        assertTrue(van.canParkInRegularSpots());
        assertFalse(van.canParkInSmallSpots());
        assertTrue(van.canParkInLargeSpots());
        assertEquals(3, van.getRegularSpotsRequired());
    }
}
