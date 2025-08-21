package model.vehicle;

/**
 * This class will be used for each type of vehicle :
 * - motorcycle
 * - cars
 * - vans
 * All of their infos are stored in the enumeration vehicle type for quick changes in configuration.
 * You can modify the amount of regular spots needed for a vehicle to park.
 */
public class Vehicle {
    /**
     * The type of the vehicule : CAR,VAN or MOTORCYCLE
     */
    private VehicleType type;

    /**
     * The owner of the vehicule, can be used to identify a vehicule
     */
    private String owner;

    public Vehicle(VehicleType type) {
        this.type = type;
    }


    public VehicleType getType() {
        return type;
    }


    public boolean canParkInRegularSpots() {
        return type.canParkInRegularSpots();
    }

    public boolean canParkInSmallSpots() {
        return type.canParkInSmallSpots();
    }

    public boolean canParkInLargeSpots() {
        return type.canParkInLargeSpots();
    }

    public int getRegularSpotsRequired() {
        return type.getRegularSpotsRequired();
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }
}