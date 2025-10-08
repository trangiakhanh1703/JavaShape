/**
 * Circle class with radius and color.
 */
public class Circle {
    protected double radius;
    protected String color;
    protected static final double PI = 3.141592653589793;

    /** Default: radius=1.0, color="red". */
    public Circle() {
        this.radius = 1.0;
        this.color = "red";
    }

    /** Circle with given radius, color="red". */
    public Circle(double radius) {
        this.radius = radius;
        this.color = "red";
    }

    /** Circle with given radius and color. */
    public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    /** @return area of the circle. */
    public double getArea() {
        return PI * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle[radius=" + radius + ",color=" + color + "]";
    }
}
