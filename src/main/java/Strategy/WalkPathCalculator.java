package Strategy;

import java.nio.file.Path;

public class WalkPathCalculator implements PathFindingStrategy {
    @Override
    public void findPathCalculator(String source, String destination) {
        System.out.println("Finding path for Walk from " + source + " to " + destination);
    }
}
