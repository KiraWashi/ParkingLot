package model.spot;

import model.vehicle.Vehicle;

public class RegularSpot extends Spot {
    /**
     * Constructor requiring spot identification
     *
     * @param spotId
     */
    public RegularSpot(int spotId) {
        super(spotId);
    }

    @Override
    public boolean canPark(Vehicle vehicle) {
        return vehicle.canParkInRegularSpots() && vehicle.getRegularSpotsRequired()<=1;
    }

    /**
     * Overloading previous method for paking methods
     * @param vehicle is the vehicle wanting to park on the spot
     * @return true if the vehicle is parked, false if it isn't
     */
    public boolean park(Vehicle vehicle) {
        if (vehicle.canParkInRegularSpots() && !isOccupied()) {
            this.parkedVehicle = vehicle;
            return true;
        }
        return false;
    }

    @Override
    public String getSpotType() {
        return "REGULAR";
    }
}