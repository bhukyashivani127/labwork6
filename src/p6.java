import java.util.Scanner;
class Point3D {

    // Data members
    int x, y, z;
    Point3D() {
        this.x = 0;
        this.y = 0;
        this.z = 0;
    }
    Point3D(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    // Method to input coordinates
    void input() {
        Scanner var1 = new Scanner(System.in);
        System.out.print("Enter x coordinate: ");
        x = var1.nextInt();
        System.out.print("Enter y coordinate: ");
        y = var1.nextInt();
        System.out.print("Enter z coordinate: ");
        z = var1.nextInt();
    }
    // Method to display coordinates
    void display()
    {
        System.out.println("Point: (" + x + ", " + y + ", " + z + ")");
    }
    // Method to compute distance between two points
    double distance(Point3D p) {
        return Math.sqrt(
                Math.pow((p.x - this.x), 2) +
                Math.pow((p.y - this.y), 2) +
                Math.pow((p.z - this.z), 2)
        );
    }
}
public class p6 {
    public static void main(String[] args) {

        // Creating origin point
        Point3D p1 = new Point3D();
        System.out.println("Origin Point:");
        p1.display();
        // Creating arbitrary point using input
        Point3D p2 = new Point3D();
        System.out.println("\nEnter coordinates for second point:");
        p2.input();
        System.out.println("\nSecond Point:");
        p2.display();
        // Calculate distance
        double dist = p1.distance(p2);
        System.out.println("\nDistance between points: " + dist);
    }
}