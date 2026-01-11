import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 3 sides of the triangle:");
        double s1 = sc.nextDouble();
        double s2 = sc.nextDouble();
        double s3 = sc.nextDouble();
        
        // Semi-perimeter
        double semi = (s1 + s2 + s3) / 2;
        
        // Area calculation
        double area = Math.sqrt(semi * (semi - s1) * (semi - s2) * (semi - s3));
        
        System.out.println("Area using Heron's Formula: " + area);
    }
}