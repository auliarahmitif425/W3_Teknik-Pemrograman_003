 public class Cylinder extends Circle {
    private double height;
    public Cylinder() {
        super();
        this.height = 1.0;
    }
    public Cylinder(double height) {
        super();
        this.height = height;
    }
    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }
    // Constructor overloading (radius, height, color)
    public Cylinder(double radius, double height, String color) {
        super(radius, color);
        this.height = height;
    }
    public double getHeight() {
        return height;
    }
    // Override getArea() sekarang menghitung luas permukaan
    @Override
    public double getArea() {
        return 2 * Math.PI * getRadius() * height
               + 2 * super.getArea();
    }
    // Perbaikan getVolume()
    public double getVolume() {
        return super.getArea() * height;
    }
   // Override toString()
    @Override
    public String toString() {
        return "Cylinder: subclass of "
                + super.toString()
                + ", height=" + height
                + ", surface area=" + getArea()
                + ", volume=" + getVolume();
    }
 }