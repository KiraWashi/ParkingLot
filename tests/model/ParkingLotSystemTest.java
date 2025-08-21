package model;

import model.spot.LargeSpot;
import model.spot.RegularSpot;
import model.spot.SmallSpot;
import org.junit.jupiter.api.*;

import model.spot.Spot;
import model.vehicle.Vehicle;
import model.vehicle.VehicleType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for the parking lot system
 */

public class ParkingLotSystemTest {

    /**
     * Unit tests for the ParkingLot class
     * Tests all parking management operations and statistics calculations
     */
    @Nested
    @DisplayName("ParkingLot Tests")
    class ParkingLotTests {

        private ParkingLot parkingLot;
        private Spot regularSpot1;
        private Spot regularSpot2;
        private Spot regularSpot3;
        private Spot smallSpot;
        private Spot largeSpot;
        private Vehicle motorcycle;
        private Vehicle car;
        private Vehicle van;

        @BeforeEach
        void setUp() {
            parkingLot = new ParkingLot();

            // Create concrete spots with different types
            regularSpot1 = new RegularSpot(1);
            regularSpot2 = new RegularSpot(2);
            regularSpot3 = new RegularSpot(3);
            smallSpot = new SmallSpot(4);
            largeSpot = new LargeSpot(5);

            // Create vehicles
            motorcycle = new Vehicle(VehicleType.MOTORCYCLE);
            motorcycle.setOwner("John Doe");
            car = new Vehicle(VehicleType.CAR);
            car.setOwner("Jane Smith");
            van = new Vehicle(VehicleType.VAN);
            van.setOwner("Bob Johnson");
        }

        @Test
        @DisplayName("Should return zero spots when parking lot is empty")
        void testEmptyParkingLot() {
            assertEquals(0, parkingLot.getTotalNumberOfSpots());
            assertEquals(0, parkingLot.getNumberOfSpotsAvailable());
            assertEquals(0, parkingLot.getNumberOfSpotsTaken());
            parkingLot.addSpot(regularSpot1);
            assertTrue(parkingLot.isEmpty());
            assertFalse(parkingLot.isFull());
        }

        @Test
        @DisplayName("Should correctly add and count spots")
        void testAddSpots() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(smallSpot);

            assertEquals(2, parkingLot.getTotalNumberOfSpots());
            assertEquals(2, parkingLot.getNumberOfSpotsAvailable());
            assertEquals(0, parkingLot.getNumberOfSpotsTaken());
        }

        @Test
        @DisplayName("Should throw exception when adding null spot")
        void testAddNullSpot() {
            assertThrows(IllegalArgumentException.class, () ->
                    parkingLot.addSpot(null));
        }

        @Test
        @DisplayName("Should correctly remove spots")
        void testRemoveSpot() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(smallSpot);

            assertTrue(parkingLot.removeSpot(regularSpot1));
            assertEquals(1, parkingLot.getTotalNumberOfSpots());
            assertFalse(parkingLot.removeSpot(regularSpot1)); // Already removed
        }

        @Test
        @DisplayName("Should throw exception when removing null spot")
        void testRemoveNullSpot() {
            assertThrows(IllegalArgumentException.class, () ->
                    parkingLot.removeSpot(null));
        }

        @Test
        @DisplayName("Should correctly calculate occupied and available spots")
        void testSpotOccupancy() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(regularSpot2);
            parkingLot.addSpot(smallSpot);

            // Park a vehicle in two spots
            parkingLot.parkVehicle(motorcycle);
            parkingLot.parkVehicle(car);


            assertEquals(3, parkingLot.getTotalNumberOfSpots());
            assertEquals(2, parkingLot.getNumberOfSpotsTaken());
            assertEquals(1, parkingLot.getNumberOfSpotsAvailable());
            assertFalse(parkingLot.isEmpty());
            assertFalse(parkingLot.isFull());
        }

        @Test
        @DisplayName("Should correctly identify full parking lot")
        void testFullParkingLot() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(smallSpot);

            parkingLot.parkVehicle(car);
            parkingLot.parkVehicle(motorcycle);

            assertTrue(parkingLot.isFull());
            assertFalse(parkingLot.isEmpty());
            assertEquals(0, parkingLot.getNumberOfSpotsAvailable());
        }

        @Test
        @DisplayName("Should count spots by type correctly")
        void testSpotCountByType() {

            parkingLot.addSpot(smallSpot);
            parkingLot.addSpot(largeSpot);
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(regularSpot2);

            // Park vehicles to occupy spots of different types
            parkingLot.parkVehicle(motorcycle); // Takes a small spot
            parkingLot.parkVehicle(van); // Takes a large spot
            parkingLot.parkVehicle(car); // Takes a regular spot
            System.out.println(parkingLot.toString());
            assertEquals(0, parkingLot.getAvailableSpotsOfType("SMALL"));
            assertEquals(1, parkingLot.getAvailableSpotsOfType("REGULAR"));
            assertEquals(0, parkingLot.getAvailableSpotsOfType("LARGE"));
            assertEquals(1, parkingLot.getOccupiedSpotsOfType("SMALL"));
            assertEquals(0, parkingLot.getAvailableSpotsOfType("LARGE"));
            assertEquals(1, parkingLot.getOccupiedSpotsOfType("REGULAR"));

        }

        @Test
        @DisplayName("Should throw exception for null or empty spot type")
        void testInvalidSpotType() {
            assertThrows(IllegalArgumentException.class, () ->
                    parkingLot.getAvailableSpotsOfType(null));
            assertThrows(IllegalArgumentException.class, () ->
                    parkingLot.getAvailableSpotsOfType(""));
            assertThrows(IllegalArgumentException.class, () ->
                    parkingLot.getAvailableSpotsOfType("   "));
        }

        @Test
        @DisplayName("Should correctly identify when specific spot type is full")
        void testSpecificSpotTypeFull() {
            parkingLot.addSpot(smallSpot);
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(regularSpot2);

            // All regular spots occupied
            parkingLot.parkVehicle(motorcycle); // The motorcycle should go in the small spot

            assertFalse(parkingLot.isSpecificSpotTypeFull("REGULAR"));
            assertTrue(parkingLot.isSpecificSpotTypeFull("SMALL"));
        }

        @Test
        @DisplayName("Should count vehicles by type correctly")
        void testVehicleCountByType() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(regularSpot2);
            parkingLot.addSpot(smallSpot);

            // Park different vehicle types
            parkingLot.parkVehicle(car);
            parkingLot.parkVehicle(motorcycle);

            assertEquals(1, parkingLot.getNumberOfSpotsTakenBySpecificVehicle(VehicleType.CAR));
            assertEquals(1, parkingLot.getNumberOfSpotsTakenBySpecificVehicle(VehicleType.MOTORCYCLE));
            assertEquals(0, parkingLot.getNumberOfSpotsTakenBySpecificVehicle(VehicleType.VAN));
        }

        @Test
        @DisplayName("Should throw exception for null vehicle type")
        void testNullVehicleType() {
            assertThrows(IllegalArgumentException.class, () ->
                    parkingLot.getNumberOfSpotsTakenBySpecificVehicle(null));
        }

        @Test
        @DisplayName("Should successfully park single-spot vehicles")
        void testParkSingleSpotVehicle() {
            parkingLot.addSpot(regularSpot1);

            assertTrue(parkingLot.parkVehicle(motorcycle));
            assertTrue(regularSpot1.isOccupied());
            assertEquals(motorcycle, regularSpot1.getVehicle());
        }

        @Test
        @DisplayName("Should successfully park multi-spot vehicles (vans)")
        void testParkMultiSpotVehicle() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(regularSpot2);
            parkingLot.addSpot(regularSpot3);

            assertTrue(parkingLot.parkVehicle(van));
            assertTrue(regularSpot1.isOccupied());
            assertTrue(regularSpot2.isOccupied());
            assertTrue(regularSpot3.isOccupied());
            assertEquals(van, regularSpot1.getVehicle());
            assertEquals(van, regularSpot2.getVehicle());
            assertEquals(van, regularSpot3.getVehicle());
        }

        @Test
        @DisplayName("Should fail to park van without consecutive spots")
        void testFailParkVanWithoutConsecutiveSpots() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(smallSpot); // This spot will break the sequence
            parkingLot.addSpot(regularSpot2);
            parkingLot.addSpot(regularSpot3);

            assertFalse(parkingLot.parkVehicle(van));
        }

        @Test
        @DisplayName("Should throw exception when parking null vehicle")
        void testParkNullVehicle() {
            assertThrows(IllegalArgumentException.class, () ->
                    parkingLot.parkVehicle(null));
        }

        @Test
        @DisplayName("Should successfully unpark single-spot vehicle")
        void testUnparkSingleSpotVehicle() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.parkVehicle(motorcycle);

            assertTrue(parkingLot.unparkVehicle(motorcycle));
            assertFalse(regularSpot1.isOccupied());
            assertNull(regularSpot1.getVehicle());
        }

        @Test
        @DisplayName("Should successfully unpark multi-spot vehicle")
        void testUnparkMultiSpotVehicle() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(regularSpot2);
            parkingLot.addSpot(regularSpot3);
            parkingLot.parkVehicle(van);

            assertTrue(parkingLot.unparkVehicle(van));
            assertFalse(regularSpot1.isOccupied());
            assertFalse(regularSpot2.isOccupied());
            assertFalse(regularSpot3.isOccupied());
            assertNull(regularSpot1.getVehicle());
            assertNull(regularSpot2.getVehicle());
            assertNull(regularSpot3.getVehicle());
        }

        @Test
        @DisplayName("Should fail to unpark vehicle not in parking lot")
        void testUnparkVehicleNotPresent() {
            parkingLot.addSpot(regularSpot1);
            assertFalse(parkingLot.unparkVehicle(motorcycle));
        }

        @Test
        @DisplayName("Should throw exception when unparking null vehicle")
        void testUnparkNullVehicle() {
            assertThrows(IllegalArgumentException.class, () ->
                    parkingLot.unparkVehicle(null));
        }

        @Test
        @DisplayName("Should find vehicle by owner")
        void testFindVehicleByOwner() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.parkVehicle(motorcycle);

            Vehicle found = parkingLot.findVehicleByOwner("John Doe");
            assertEquals(motorcycle, found);
        }

        @Test
        @DisplayName("Should return null for non-existent owner")
        void testFindVehicleByOwnerNotFound() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.parkVehicle(motorcycle);
            assertNull(parkingLot.findVehicleByOwner("Non Existent"));
        }

        @Test
        @DisplayName("Should return null for null or empty owner")
        void testFindVehicleByInvalidOwner() {
            assertNull(parkingLot.findVehicleByOwner(null));
            assertNull(parkingLot.findVehicleByOwner(""));
            assertNull(parkingLot.findVehicleByOwner("   "));
        }

        @Test
        @DisplayName("Should correctly check space availability for different vehicle types")
        void testHasSpaceForVehicle() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(smallSpot);

            assertTrue(parkingLot.hasSpaceForVehicle(VehicleType.MOTORCYCLE));
            assertTrue(parkingLot.hasSpaceForVehicle(VehicleType.CAR));
            assertFalse(parkingLot.hasSpaceForVehicle(VehicleType.VAN)); // Needs 3 consecutive spots
        }

        @Test
        @DisplayName("Should return false for null vehicle type")
        void testHasSpaceForNullVehicleType() {
            assertFalse(parkingLot.hasSpaceForVehicle(null));
        }

        @Test
        @DisplayName("Should return defensive copy of spots list")
        void testGetSpots() {
            parkingLot.addSpot(regularSpot1);
            List<Spot> spots = parkingLot.getSpots();

            assertEquals(1, spots.size());

            // Modifying returned list should not affect original
            spots.clear();
            assertEquals(1, parkingLot.getTotalNumberOfSpots());
        }

        @Test
        @DisplayName("Should correctly implement toString")
        void testToString() {
            parkingLot.addSpot(regularSpot1);
            parkingLot.addSpot(regularSpot2);

            parkingLot.parkVehicle(car); // Takes one spot

            String expected = "ParkingLot{totalSpots=2, occupiedSpots=1, availableSpots=1}";
            assertEquals(expected, parkingLot.toString());
        }

        @Test
        @DisplayName("Should correctly implement equals and hashCode")
        void testEqualsAndHashCode() {
            ParkingLot parkingLot1 = new ParkingLot();
            ParkingLot parkingLot2 = new ParkingLot();

            parkingLot1.addSpot(regularSpot1);
            parkingLot2.addSpot(regularSpot1);

            assertEquals(parkingLot1, parkingLot2);
            assertEquals(parkingLot1.hashCode(), parkingLot2.hashCode());
        }
    }


    /**
     * Edge case and error handling tests
     */
    @Nested
    @DisplayName("Edge Case Tests")
    class EdgeCaseTests {

        private ParkingLot parkingLot;

        @BeforeEach
        void setUp() {
            parkingLot = new ParkingLot();
        }

        @Test
        @DisplayName("Should handle empty parking lot operations gracefully")
        void testEmptyParkingLotOperations() {
            Vehicle car = new Vehicle(VehicleType.CAR);

            assertFalse(parkingLot.parkVehicle(car));
            assertFalse(parkingLot.unparkVehicle(car));
            assertNull(parkingLot.findVehicleByOwner("Anyone"));
            assertFalse(parkingLot.hasSpaceForVehicle(VehicleType.MOTORCYCLE));
            assertEquals(0, parkingLot.getAvailableSpotsOfType("REGULAR"));
        }

        @Test
        @DisplayName("Should handle parking lot with only incompatible spots")
        void testIncompatibleSpots() {
            // Create parking lot with only small spots
            parkingLot.addSpot(new SmallSpot(1));
            parkingLot.addSpot(new SmallSpot(2));

            Vehicle car = new Vehicle(VehicleType.CAR);
            Vehicle van = new Vehicle(VehicleType.VAN);

            // Car and van cannot park in small spots
            assertFalse(parkingLot.parkVehicle(car));
            assertFalse(parkingLot.parkVehicle(van));

            // But motorcycle can
            Vehicle motorcycle = new Vehicle(VehicleType.MOTORCYCLE);
            assertTrue(parkingLot.parkVehicle(motorcycle));
        }

        @Test
        @DisplayName("Should handle vehicle with same reference in multiple spots (van scenario)")
        void testSameVehicleMultipleSpots() {
            parkingLot.addSpot(new RegularSpot(1));
            parkingLot.addSpot(new RegularSpot(2));
            parkingLot.addSpot(new RegularSpot(3));

            Vehicle van = new Vehicle(VehicleType.VAN);
            van.setOwner("Van Owner");

            assertTrue(parkingLot.parkVehicle(van));

            // Van should occupy 3 spots but count as 1 vehicle
            assertEquals(3, parkingLot.getNumberOfSpotsTaken());
            assertEquals(3, parkingLot.getNumberOfSpotsTakenBySpecificVehicle(VehicleType.VAN));

            // Should find the van by owner
            assertEquals(van, parkingLot.findVehicleByOwner("Van Owner"));

            // Unparking should clear all spots
            assertTrue(parkingLot.unparkVehicle(van));
            assertEquals(0, parkingLot.getNumberOfSpotsTaken());
            assertNull(parkingLot.findVehicleByOwner("Van Owner"));
        }

        /**
         * Concrete spot implementations for edge case testing
         */
        private static class RegularSpot extends Spot {
            public RegularSpot(int spotId) {
                super(spotId);
            }

            @Override
            public boolean canPark(Vehicle vehicle) {
                return vehicle.canParkInRegularSpots();
            }

            @Override
            public String getSpotType() {
                return "REGULAR";
            }
        }

        private static class SmallSpot extends Spot {
            public SmallSpot(int spotId) {
                super(spotId);
            }

            @Override
            public boolean canPark(Vehicle vehicle) {
                return vehicle.canParkInSmallSpots();
            }

            @Override
            public String getSpotType() {
                return "SMALL";
            }
        }
    }
}