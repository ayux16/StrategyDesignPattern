package Factory;

import Strategy.*;

public class PathFindingFactory {
    public static PathFindingStrategy getPathFindingFactory(String Mode) {
        if (Mode.equals("Walk")) {
            return new WalkPathCalculator();
        }
        else if (Mode.equals("Car")){
            return new CarPathFindingStrategy();
        }
        else if (Mode.equals("Bike")){
            return new BikePathCalculator();
        }
        else {
            throw new IllegalArgumentException("Invalid mode of transportation: " + Mode);
        }
    }
}
