package model.spot;

import model.vehicle.Vehicle;

/**
 * This class is used to represent the common fields between each type of spot
 */
public abstract class Spot {
    /**
     * The id of the spot, used to differentiate the spots of the parking
     */
    private final int spotId;

    /**
     * The vehicle parked on this spot
     */
    Vehicle parkedVehicle;

    /**
     * This method will be used to determine whether a vehicle can park on this spot
     * This method needs to be implemented for each type of spots
     * @param vehicle the vehicle trying to park on the spot
     * @return true if it can park on this spot, false if it can't
     */
    public abstract boolean canPark(Vehicle vehicle);

    /**
     * This method allows you to get the type of the spot as a string
     * This part could be enhanced by using an enum instead of a string
     * @return the string containing the type of spot
     */
    public abstract String getSpotType();


    /**
     * Constructor requiring spot identification
     */
    public Spot(int spotId) {
        this.spotId = spotId;
    }

    /**
     * This method allows you to park a vehicle on a spot, only if it's available and the vehicle an park on it
     * @param vehicle is the vehicle wanting to park on the spot
     * @return true if the vehicle is parked, false if it isn't
     */
    public boolean park(Vehicle vehicle) {
        if (canPark(vehicle) && !isOccupied()) {
            this.parkedVehicle = vehicle;
            return true;
        }
        return false;
    }

    /**
     * Simply unpark the vehicle on this spot
     * Could be upgraded to check if you are the owner of the vehicle
     */
    public void unpark() {
        this.parkedVehicle = null;
    }

    public boolean isOccupied() {
        return parkedVehicle != null;
    }

    public Vehicle getVehicle() {
        return parkedVehicle;
    }

    /**
     * Gets the unique identifier for this spot
     */
    public int getSpotId() {
        return spotId;
    }

    @Override
    public String toString() {
        return String.format("%s[%s] - %s",
                getSpotType(),
                spotId,
                isOccupied() ? "OCCUPIED by " + parkedVehicle.getType() : "AVAILABLE");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Spot spot = (Spot) obj;
        return spotId == spot.spotId;
    }

    @Override
    public int hashCode() {
        return spotId;
    }
}