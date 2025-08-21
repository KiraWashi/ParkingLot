package model.spot;

import model.vehicle.Vehicle;

public class LargeSpot extends Spot {
    /**
     * Constructor requiring spot identification
     *
     * @param spotId
     */
    public LargeSpot(int spotId) {
        super(spotId);
    }

    @Override
    public boolean canPark(Vehicle vehicle) {
        return vehicle.canParkInLargeSpots();
    }

    @Override
    public String getSpotType() {
        return "LARGE";
    }
}