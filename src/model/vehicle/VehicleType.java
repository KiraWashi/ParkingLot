package model.vehicle;

/**
 * This class contains for each the type of vehicle :
 * - in which type of spots they can park
 * - the amount of regular spots they need to park
 */
public enum VehicleType {
    MOTORCYCLE(1,true,true,true ),
    CAR(1, true,false, true),
    VAN(3, true, false, true);

    private final int regularSpotsRequired;
    private final boolean canParkInRegularSpots;
    private final boolean canParkInSmallSpots;
    private final boolean canParkInLargeSpots;

    VehicleType(int spotsRequired, boolean canParkInRegularSpots, boolean canParkInSmallSpots, boolean canParkInLargeSpots) {
        this.regularSpotsRequired = spotsRequired;
        this.canParkInRegularSpots = canParkInRegularSpots;
        this.canParkInSmallSpots = canParkInSmallSpots;
        this.canParkInLargeSpots = canParkInLargeSpots;
    }

    public int getRegularSpotsRequired() {
        return regularSpotsRequired;
    }

    public boolean canParkInRegularSpots() {
        return canParkInRegularSpots;
    }
    public boolean canParkInSmallSpots() {
        return canParkInSmallSpots;
    }
    public boolean canParkInLargeSpots() {
        return canParkInLargeSpots;
    }
}