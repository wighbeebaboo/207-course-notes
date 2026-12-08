/**
 * Represents a rectangle with a width and a height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructs a rectangle with the given dimensions.
     *
     * @param w the width
     * @param h the height
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Returns the area of the rectangle.
     *
     * @return the area
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle by the given factor.
     *
     * @param factor the scaling factor
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Compares the area of this rectangle with another rectangle.
     *
     * @param other the other rectangle
     * @return true if this rectangle has a larger area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}