import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Original Selling Price: ");
        double initialPrice = sc.nextDouble();
        
        System.out.print("Discount Percentage: ");
        double offPercent = sc.nextDouble();
        
        double savings = (initialPrice * offPercent) / 100;
        double finalPrice = initialPrice - savings;
        
        System.out.println("Price after discount: " + finalPrice);
    }
}