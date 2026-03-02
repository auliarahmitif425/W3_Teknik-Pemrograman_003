public class TestCylinder {
    public static void main(String[] args) {

        Cylinder c1 = new Cylinder();
        Cylinder c2 = new Cylinder(10.0);
        Cylinder c3 = new Cylinder(2.0, 10.0);

        System.out.println("Cylinder 1: " + c1);
        System.out.println("Cylinder 2: " + c2);
        System.out.println("Cylinder 3: " + c3);
    }
}