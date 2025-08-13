
public class Area {
    
    public Area(double length, double breadth) {
        System.out.println("Area of rectangle: " + (length * breadth));
    }

    public Area(double radius) {
        System.out.println("Area of circle: " + (Math.PI * radius * radius));
    }

    public Area(float side) {
        System.out.println("Area of square: " + (side * side));
    }

    public Area(double base, double height, boolean isTriangle) {
        if (isTriangle) {
            System.out.println("Area of triangle: " + (0.5 * base * height));
        } else {
            System.out.println("Area: " + (base * height));
        }
    }

}
