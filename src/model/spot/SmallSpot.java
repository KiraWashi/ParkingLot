package model.spot;


import model.vehicle.Vehicle;

public class SmallSpot extends Spot {
    /**
     * Constructor requiring spot identification
     *
     * @param spotId
     */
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