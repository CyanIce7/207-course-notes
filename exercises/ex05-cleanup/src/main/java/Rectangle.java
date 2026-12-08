/**
 * A rectangle with a width and height, able to report its area and scale itself.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given dimensions.
     *
     * @param w the width of the rectangle
     * @param h the height of the rectangle
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return the area, computed as width times height
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales this rectangle by the given factor.
     *
     * @param factor the multiplier applied to both width and height
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Reports whether this rectangle has a larger area than another.
     *
     * @param other the rectangle to compare against
     * @return true if this rectangle's area is larger than the other's
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}