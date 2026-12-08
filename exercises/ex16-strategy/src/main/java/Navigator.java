/**
 * A navigator that delegates to a direction-generating strategy.
 */
public class Navigator {

    private DirectionGenerator generator;

    /**
     * Creates a Navigator that uses the given strategy.
     *
     * @param generator the initial strategy
     */
    public Navigator(DirectionGenerator generator) {
        this.generator = generator;
    }

    /**
     * Switches to a different strategy.
     *
     * @param generator the new strategy
     */
    public void setDirectionGenerator(DirectionGenerator generator) {
        this.generator = generator;
    }

    /**
     * Returns directions using the current strategy.
     *
     * @param destination where to go
     * @return the generated directions
     */
    public String getDirections(String destination) {
        return generator.getDirections(destination);
    }
}
