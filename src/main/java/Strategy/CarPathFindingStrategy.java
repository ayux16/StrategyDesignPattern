package Strategy;

public class CarPathFindingStrategy implements PathFindingStrategy {

    @Override
    public void findPathCalculator(String source, String destination) {
        System.out.println("Finding path for Car from " + source + " to " + destination);
    }
}
