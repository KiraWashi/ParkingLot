package model;

import model.spot.Spot;
import model.vehicle.Vehicle;
import model.vehicle.VehicleType;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a parking lot with its spots and management operations.
 * This class manages spot occupation and calculates various statistics.
 *
 * @author Léo PAUGAM
 * @version 1.0
 */
public class ParkingLot {

    /**
     * List of parking spots in the parking lot.
     */
    private final List<Spot> spots = new ArrayList<>();

    /**
     * Returns the total number of spots in the parking lot.
     *
     * @return the total number of spots (occupied and available)
     */
    public int getTotalNumberOfSpots() {
        return spots.size();
    }

    /**
     * Returns the number of available (free) spots.
     *
     * @return the number of available spots
     */
    public long getNumberOfSpotsAvailable() {
        return getTotalNumberOfSpots() - getNumberOfSpotsTaken();
    }

    /**
     * Checks if the parking lot is full.
     *
     * @return true if all spots are occupied, false otherwise
     */
    public boolean isFull() {
        return spots.size() == getNumberOfSpotsTaken();
    }

    /**
     * Checks if the parking lot is empty.
     *
     * @return true if no spots are occupied, false otherwise
     */
    public boolean isEmpty() {
        return getNumberOfSpotsTaken() == 0;
    }

    /**
     * Returns the number of occupied spots.
     *
     * @return the number of currently occupied spots
     */
    public long getNumberOfSpotsTaken() {
        return spots.stream()
                .filter(Spot::isOccupied)
                .count();
    }

    /**
     * Private method used to compute the total number of spots of a specific type
     * based on their occupation status.
     *
     * @param spotType the spot type to search for (e.g., "REGULAR", "LARGE", "SMALL")
     * @param occupied true to count occupied spots, false to count available ones
     * @return the number of spots of the specified type with the requested occupation status
     * @throws IllegalArgumentException if spotType is null or empty
     */
    private long getTotalNumberOfSpecificSpot(String spotType, boolean occupied) {
        if (spotType == null || spotType.trim().isEmpty()) {
            throw new IllegalArgumentException("Spot type cannot be null or empty");
        }

        return spots.stream()
                .filter(spot -> spot.isOccupied() == occupied
                        && Objects.equals(spot.getSpotType(), spotType))
                .count();
    }

    /**
     * Checks if all spots of a specific type are occupied.
     *
     * @param spotType the spot type to check (e.g., "REGULAR", "LARGE", "SMALL")
     * @return true if all spots of this type are occupied, false otherwise
     * @throws IllegalArgumentException if spotType is null or empty
     */
    public boolean isSpecificSpotTypeFull(String spotType) {
        if (spotType == null || spotType.trim().isEmpty()) {
            throw new IllegalArgumentException("Spot type cannot be null or empty");
        }

        long totalSpots = getTotalNumberOfSpecificSpot(spotType, true) +
                getTotalNumberOfSpecificSpot(spotType, false);
        long occupiedSpots = getTotalNumberOfSpecificSpot(spotType, true);

        return totalSpots > 0 && totalSpots == occupiedSpots;
    }

    /**
     * Returns the number of spots taken by a specific vehicle type.
     * It can be used to know how many spots vans are occupying.
     *
     * @param vehicleType the vehicle type to count spots for
     * @return the effective number of spots occupied by this vehicle type
     * @throws IllegalArgumentException if vehicleType is null
     */
    public long getNumberOfSpotsTakenBySpecificVehicle(VehicleType vehicleType) {
        if (vehicleType == null) {
            throw new IllegalArgumentException("Vehicle type cannot be null");
        }

        // Calculate effective number of vehicles parked for the type
        return spots.stream()
                .filter(spot -> spot.isOccupied()
                        && spot.getVehicle() != null
                        && spot.getVehicle().getType() == vehicleType)
                .count();
    }

    /**
     * Adds a spot to the parking lot.
     *
     * @param spot the spot to add
     * @throws IllegalArgumentException if spot is null
     */
    public void addSpot(Spot spot) {
        if (spot == null) {
            throw new IllegalArgumentException("Spot cannot be null");
        }
        spots.add(spot);
    }

    /**
     * Removes a spot from the parking lot.
     *
     * @param spot the spot to remove
     * @return true if the spot was removed, false if it wasn't present
     * @throws IllegalArgumentException if spot is null
     */
    public boolean removeSpot(Spot spot) {
        if (spot == null) {
            throw new IllegalArgumentException("Spot cannot be null");
        }
        return spots.remove(spot);
    }

    /**
     * Returns a copy of the spots list to prevent external modifications.
     *
     * @return a new list containing all parking spots
     */
    public List<Spot> getSpots() {
        return new ArrayList<>(spots);
    }

    /**
     * Returns the number of available spots of a specific type.
     *
     * @param spotType the type of spot to count (e.g., "REGULAR", "LARGE", "SMALL")
     * @return the number of available spots of the specified type
     * @throws IllegalArgumentException if spotType is null or empty
     */
    public long getAvailableSpotsOfType(String spotType) {
        return getTotalNumberOfSpecificSpot(spotType, false);
    }

    /**
     * Returns the number of occupied spots of a specific type.
     *
     * @param spotType the type of spot to count (e.g., "REGULAR", "LARGE", "SMALL")
     * @return the number of occupied spots of the specified type
     * @throws IllegalArgumentException if spotType is null or empty
     */
    public long getOccupiedSpotsOfType(String spotType) {
        return getTotalNumberOfSpecificSpot(spotType, true);
    }

    /**
     * Attempts to park a vehicle in the parking lot
     * Handles multi-spot requirements for vans
     */
    public boolean parkVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        if (vehicle.getRegularSpotsRequired()>1 ) {
            // Multi-spot parking (vans) - find consecutive regular spots
            if(!parkInMultipleSpots(vehicle, vehicle.getRegularSpotsRequired())){
                return parkInSingleSpot(vehicle);
            }else{
                return true;
            }
        } else {

            // Single spot parking - find any suitable spot
            return parkInSingleSpot(vehicle);
        }
    }

    /**
     * Parks a vehicle in a single spot
     */
    private boolean parkInSingleSpot(Vehicle vehicle) {
        for (Spot spot : spots) {
            if (spot.canPark(vehicle) && !spot.isOccupied()) {
                return spot.park(vehicle);
            }
        }
        return false;
    }

    /**
     * Parks a vehicle that requires multiple consecutive regular spots
     */
    private boolean parkInMultipleSpots(Vehicle vehicle, int requiredSpots) {
        List<Spot> consecutiveSpots = findConsecutiveSpotsOfType(requiredSpots,"REGULAR");

        if (consecutiveSpots.size() == requiredSpots) {
            // Park the vehicle in all consecutive spots
            for (Spot spot : consecutiveSpots) {
                spot.park(vehicle);
            }
            return true;
        }
        return false;
    }

    /**
     * Finds a series of consecutive available spots of a specific type.
     * @param requiredCount The number of consecutive spots required.
     * @param spotType      The type of spot to find
     * @return A list of consecutive spots, or an empty list if none are found.
     */
    public List<Spot> findConsecutiveSpotsOfType(int requiredCount, String spotType) {
        //check feasability
        if (requiredCount <= 0 || requiredCount > this.spots.size()) {
            return new ArrayList<>();
        }

        List<Spot> consecutiveSpots = new ArrayList<>();
        int consecutiveCount = 0;
        for (Spot currentSpot : this.spots) {
            if (!currentSpot.isOccupied() && currentSpot.getSpotType().equals(spotType)) {
                consecutiveCount++;
                consecutiveSpots.add(currentSpot);
                if (consecutiveCount == requiredCount) {
                    return consecutiveSpots;
                }
            } else {
                //reset
                consecutiveCount = 0;
                consecutiveSpots.clear();
            }
        }
        return new ArrayList<>();
    }

    /**
     * Unparks a vehicle by finding it in the parking lot
     * Handles multi-spot vehicles properly
     */
    public boolean unparkVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        List<Spot> spotsToUnpark = new ArrayList<>();

        // Find all spots occupied by this vehicle
        for (Spot spot : spots) {
            if (spot.isOccupied() && Objects.equals(spot.getVehicle(), vehicle)) {
                spotsToUnpark.add(spot);
            }
        }

        if (!spotsToUnpark.isEmpty()) {
            // Unpark from all occupied spots
            for (Spot spot : spotsToUnpark) {
                spot.unpark();
            }
            return true;
        }
        return false;
    }

    /**
     * Finds a vehicle by its owner
     */
    public Vehicle findVehicleByOwner(String owner) {
        if (owner == null || owner.trim().isEmpty()) {
            return null;
        }

        return spots.stream()
                .filter(Spot::isOccupied)
                .map(Spot::getVehicle)
                .filter(vehicle -> Objects.equals(vehicle.getOwner(), owner))
                .findFirst()
                .orElse(null);
    }

    /**
     * Gets spot by ID
     */
    public Spot getSpotById(String spotId) {
        if (spotId == null || spotId.trim().isEmpty()) {
            return null;
        }

        return spots.stream()
                .filter(spot -> Objects.equals(spot.getSpotId(), spotId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Checks if there's enough space for a vehicle type
     */
    public boolean hasSpaceForVehicle(VehicleType vehicleType) {
        if (vehicleType == null) {
            return false;
        }

        int requiredSpots = vehicleType.getRegularSpotsRequired();

        if (requiredSpots == 1) {
            // Check for any suitable single spot
            return spots.stream()
                    .anyMatch(spot -> !spot.isOccupied() &&
                            (vehicleType.canParkInSmallSpots() && "SMALL".equals(spot.getSpotType()) ||
                                    vehicleType.canParkInRegularSpots() && "REGULAR".equals(spot.getSpotType()) ||
                                    vehicleType.canParkInLargeSpots() && "LARGE".equals(spot.getSpotType())));
        } else {
            // Check for consecutive regular spots
            return findConsecutiveSpotsOfType(requiredSpots,"REGULAR").size() == requiredSpots;
        }
    }

    @Override
    public String toString() {
        return String.format("ParkingLot{totalSpots=%d, occupiedSpots=%d, availableSpots=%d}",
                getTotalNumberOfSpots(),
                getNumberOfSpotsTaken(),
                getNumberOfSpotsAvailable());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ParkingLot that = (ParkingLot) obj;
        return Objects.equals(spots, that.spots);
    }

    @Override
    public int hashCode() {
        return Objects.hash(spots);
    }
}