public class Main {
    public static void main(String[] args) {
        Circle c = new Circle(2.5, "blue");
        System.out.println(c);  // in Circle[radius=2.5,color=blue]
        System.out.println("Diện tích Circle: " + c.getArea());

        Cylinder cyl = new Cylinder(2.5, "green", 5.0);
        System.out.println(cyl); // in Cylinder[Circle[radius=2.5,color=green],height=5.0]
        System.out.println("Diện tích Cylinder: " + cyl.getArea());
        System.out.println("Thể tích Cylinder: " + cyl.getVolume());
    }
}
