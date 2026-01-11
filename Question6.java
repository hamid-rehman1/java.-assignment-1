import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Length of top side (a): ");
        double sideA = scan.nextDouble();
        
        System.out.print("Length of bottom side (b): ");
        double sideB = scan.nextDouble();
        
        System.out.print("Perpendicular height (h): ");
        double height = scan.nextDouble();
        
        double area = (height * (sideA + sideB)) / 2;
        
        System.out.println("The area of the trapezoid is: " + area);
    }
}