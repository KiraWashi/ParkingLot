package model;

import model.spot.LargeSpot;
import model.spot.SmallSpot;
import model.vehicle.Vehicle;
import model.vehicle.VehicleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive unit tests for the Spot hierarchy
 * Tests cover LargeSpot and general Spot functionality
 */
public class SpotTest {

    
    // Test vehicles representing different types
    private Vehicle car;
    private Vehicle van;
    private Vehicle motorcycle;
    

    @BeforeEach
    void setUp() {
        
        car = new Vehicle(VehicleType.CAR);
        van = new Vehicle(VehicleType.VAN);
        motorcycle = new Vehicle(VehicleType.MOTORCYCLE);
        
    }

    @Nested
    @DisplayName("LargeSpot Tests")
    public class LargeSpotTests {

        @Test
        @DisplayName("Should create LargeSpot with correct ID and type")
        void testLargeSpotCreation() {
            // Given
            int spotId = 101;

            // When
            LargeSpot largeSpot = new LargeSpot(spotId);

            // Then
            assertEquals(spotId, largeSpot.getSpotId());
            assertEquals("LARGE", largeSpot.getSpotType());
            assertFalse(largeSpot.isOccupied());
            assertNull(largeSpot.getVehicle());
        }

        @Test
        @DisplayName("Should allow vehicles that can park in large spots")
        void testCanParkVehiclesThatFitInLargeSpots() {
            // Given
            LargeSpot largeSpot = new LargeSpot(1);

            // When & Then
            assertTrue(largeSpot.canPark(car), "Car should be able to park in large spot");
            assertTrue(largeSpot.canPark(van), "Van should be able to park in large spot");
            assertTrue(largeSpot.canPark(motorcycle), "Motorcycle should be able to park in large spot");
        }


        @Test
        @DisplayName("Should successfully park a valid vehicle")
        void testSuccessfulParking() {
            // Given
            LargeSpot largeSpot = new LargeSpot(1);

            // When
            boolean parked = largeSpot.park(car);

            // Then
            assertTrue(parked, "Car should be successfully parked");
            assertTrue(largeSpot.isOccupied(), "Spot should be occupied after parking");
            assertEquals(car, largeSpot.getVehicle(), "Parked vehicle should be the car");
        }

        @Test
        @DisplayName("Should not park vehicle when spot is already occupied")
        void testParkingWhenSpotOccupied() {
            // Given
            LargeSpot largeSpot = new LargeSpot(1);
            largeSpot.park(car);

            // When
            boolean secondParkingResult = largeSpot.park(van);

            // Then
            assertFalse(secondParkingResult, "Should not be able to park when spot is occupied");
            assertTrue(largeSpot.isOccupied(), "Spot should remain occupied");
            assertEquals(car, largeSpot.getVehicle(), "Original vehicle should remain parked");
        }


        @Test
        @DisplayName("Should successfully unpark vehicle")
        void testUnparking() {
            // Given
            LargeSpot largeSpot = new LargeSpot(1);
            largeSpot.park(car);

            // When
            largeSpot.unpark();

            // Then
            assertFalse(largeSpot.isOccupied(), "Spot should be unoccupied after unparking");
            assertNull(largeSpot.getVehicle(), "No vehicle should be present after unparking");
        }

        @Test
        @DisplayName("Should allow parking after unparking")
        void testParkingAfterUnparking() {
            // Given
            LargeSpot largeSpot = new LargeSpot(1);
            largeSpot.park(car);
            largeSpot.unpark();

            // When
            boolean reparked = largeSpot.park(van);

            // Then
            assertTrue(reparked, "Should be able to park after unparking");
            assertTrue(largeSpot.isOccupied(), "Spot should be occupied again");
            assertEquals(van, largeSpot.getVehicle(), "New vehicle should be parked");
        }
    }


    @Nested
    @DisplayName("SmallSpot Tests")
    public class SmallSpotTests {

        @Test
        @DisplayName("Should create SmallSpot with correct properties")
        void testSmallSpotCreation() {
            // Given
            int spotId = 301;

            // When
            SmallSpot smallSpot = new SmallSpot(spotId);

            // Then
            assertEquals(spotId, smallSpot.getSpotId());
            assertEquals("SMALL", smallSpot.getSpotType());
            assertFalse(smallSpot.isOccupied());
        }

        @Test
        @DisplayName("Should only allow motorcycles")
        void testSmallSpotVehicleCompatibility() {
            // Given
            SmallSpot smallSpot = new SmallSpot(1);

            // When & Then
            assertFalse(smallSpot.canPark(car), "Car should not fit in small spot");
            assertFalse(smallSpot.canPark(van), "Van should not fit in small spot");
            assertTrue(smallSpot.canPark(motorcycle), "Motorcycle should fit in small spot");
        }
    }

    @Nested
    @DisplayName("General Spot Functionality Tests")
    public class GeneralSpotTests {

        @Test
        @DisplayName("Should correctly implement toString method")
        void testToStringMethod() {
            // Given
            LargeSpot emptySpot = new LargeSpot(123);
            LargeSpot occupiedSpot = new LargeSpot(456);
            occupiedSpot.park(car);

            // When
            String emptySpotString = emptySpot.toString();
            String occupiedSpotString = occupiedSpot.toString();

            // Then
            assertEquals("LARGE[123] - AVAILABLE", emptySpotString);
            assertEquals("LARGE[456] - OCCUPIED by CAR", occupiedSpotString);
        }

        @Test
        @DisplayName("Should correctly implement equals method")
        void testEqualsMethod() {
            // Given
            LargeSpot spot1 = new LargeSpot(100);
            LargeSpot spot2 = new LargeSpot(100);
            LargeSpot spot3 = new LargeSpot(200);
            // When & Then
            assertEquals(spot1, spot2, "Spots with same ID should be equal");
            assertNotEquals(spot1, spot3, "Spots with different IDs should not be equal");
            assertNotEquals(null, spot1, "Spot should not equal null");
        }

        @Test
        @DisplayName("Should correctly implement hashCode method")
        void testHashCodeMethod() {
            // Given
            LargeSpot spot1 = new LargeSpot(100);
            LargeSpot spot2 = new LargeSpot(100);
            LargeSpot spot3 = new LargeSpot(200);

            // When & Then
            assertEquals(spot1.hashCode(), spot2.hashCode(), "Equal spots should have same hash code");
            assertNotEquals(spot1.hashCode(), spot3.hashCode(), "Different spots should have different hash codes");
        }

        @Test
        @DisplayName("Should handle unparking empty spot gracefully")
        void testUnparkingEmptySpot() {
            // Given
            LargeSpot emptySpot = new LargeSpot(1);

            // When & Then
            assertDoesNotThrow(emptySpot::unpark, "Unparking empty spot should not throw exception");
            assertFalse(emptySpot.isOccupied(), "Spot should remain unoccupied");
            assertNull(emptySpot.getVehicle(), "No vehicle should be present");
        }

        @Test
        @DisplayName("Should maintain spot ID immutability")
        void testSpotIdImmutability() {
            // Given
            int originalId = 999;
            LargeSpot spot = new LargeSpot(originalId);

            // When
            int retrievedId = spot.getSpotId();

            // Then
            assertEquals(originalId, retrievedId, "Spot ID should remain unchanged");
            // Note: Since spotId is final, we can't directly test immutability,
            // but this test ensures the getter returns the correct value
        }
    }

    @Nested
    @DisplayName("Edge Cases and Error Handling")
    public class EdgeCasesTests {

        @Test
        @DisplayName("Should handle parking null vehicle gracefully")
        void testParkingNullVehicle() {
            // Given
            LargeSpot spot = new LargeSpot(1);

            // When & Then
            assertThrows(NullPointerException.class, () -> spot.park(null),
                    "Parking null vehicle should throw NullPointerException");
        }

        @Test
        @DisplayName("Should handle canPark with null vehicle gracefully")
        void testCanParkNullVehicle() {
            // Given
            LargeSpot spot = new LargeSpot(1);

            // When & Then
            assertThrows(NullPointerException.class, () -> spot.canPark(null),
                    "Checking canPark with null vehicle should throw NullPointerException");
        }

        @Test
        @DisplayName("Should handle negative spot IDs")
        void testNegativeSpotId() {
            // Given
            int negativeId = -1;

            // When
            LargeSpot spot = new LargeSpot(negativeId);

            // Then
            assertEquals(negativeId, spot.getSpotId(), "Negative spot ID should be accepted");
            assertEquals("LARGE[-1] - AVAILABLE", spot.toString(), "toString should handle negative ID");
        }

        @Test
        @DisplayName("Should handle zero spot ID")
        void testZeroSpotId() {
            // Given
            int zeroId = 0;

            // When
            LargeSpot spot = new LargeSpot(zeroId);

            // Then
            assertEquals(zeroId, spot.getSpotId(), "Zero spot ID should be accepted");
            assertEquals("LARGE[0] - AVAILABLE", spot.toString(), "toString should handle zero ID");
        }
    }
}