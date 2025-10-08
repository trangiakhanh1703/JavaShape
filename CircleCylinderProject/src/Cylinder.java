/**
 * Cylinder class extends Circle, adds height.
 */
public class Cylinder extends Circle {
    private double height;

    /** Default: radius=1.0, color="red", height=1.0. */
    public Cylinder() {
        super();
        this.height = 1.0;
    }

    /** Cylinder with radius, color, height. */
    public Cylinder(double radius, String color, double height) {
        super(radius, color);
        this.height = height;
    }

    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }

    /** @return surface area of the cylinder. */
    @Override
    public double getArea() {
        return 2 * PI * radius * height + 2 * super.getArea();
    }

    /** @return volume of the cylinder. */
    public double getVolume() {
        return super.getArea() * height;
    }

    @Override
    public String toString() {
        return "Cylinder[" + super.toString() + ",height=" + height + "]";
    }
}
