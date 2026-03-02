/**
 * The Circle class models a circle with a radius and color.
 */
public class Circle { // Save as "Circle.java"
    // private instance variable, not accessible from outside this class
    private double radius;
    private String color;
    
    // Constructors (overloaded)
   /** Constructs a Circle instance with default value for radius and color */
    public Circle() {
        radius = 1.0;
        color = "yellow";
    }
    /** Constructs a Circle instance with the given radius and default color */
    public Circle(double r) {
        radius = r;
        color = "yellow";
    }
    // Constructor with radius and color (modifikasi)
    public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }
    // Getter for radius
    public double getRadius() {
        return radius;
    }
    // Getter for color (modifikasi)
    public String getColor() {
        return color;
    }
    // Setter for color (modifikasi)
    public void setColor(String color) {
        this.color = color;
    }
    // Method to calculate area
    public double getArea() {
        return radius * radius * Math.PI;
    }
    public String toString() {
        return "Circle[radius=" + radius + ", color=" + color + "]";
    }
}