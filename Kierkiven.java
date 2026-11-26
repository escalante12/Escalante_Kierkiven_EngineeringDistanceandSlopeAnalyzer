/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kierkiven;

/**
 *
 * @author Escalante_CPE113
 */
public class Kierkiven {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        mari pointA = new mari(3, 4);
        mari pointB = new mari(9, 12);
        mari pointC = new mari(9, 20);

        double distanceAB = pointA.calculateDistance(pointB);
        double slopeAB = pointA.calculateSlope(pointB);

        double distanceBC = pointB.calculateDistance(pointC);
        String slopeBC;
        try {
            slopeBC = String.format("%.2f", pointB.calculateSlope(pointC));
        } catch (ArithmeticException e) {
            slopeBC = e.getMessage();
        }

        System.out.println("===== ENGINEERING DISTANCE AND SLOPE ANALYZER =====\n");
        System.out.printf("Point A: (%.2f, %.2f)%n", pointA.getX(), pointA.getY());
        System.out.printf("Point B: (%.2f, %.2f)%n\n", pointB.getX(), pointB.getY());
        System.out.printf("Distance: %.2f units%n", distanceAB);
        System.out.printf("Slope: %.2f%n", slopeAB);
    }
}
