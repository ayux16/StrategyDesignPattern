package Strategy;

public class BikePathCalculator implements PathFindingStrategy {
    @Override
    public void findPathCalculator(String source, String destination) {
        System.out.println("Finding path for Bike from " + source + " to " + destination);
    }
}
