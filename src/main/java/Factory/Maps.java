package Factory;

import Strategy.PathFindingStrategy;

public class Maps {
    public static void findPath(String source, String destination, String mode) {
        PathFindingStrategy pathFindingStrategy = PathFindingFactory.getPathFindingFactory(mode);
        pathFindingStrategy.findPathCalculator(source, destination);
    }
}
