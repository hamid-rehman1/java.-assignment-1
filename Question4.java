import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        
        System.out.print("Enter the current discounted price: ");
        double currentPrice = kb.nextDouble();
        
        System.out.print("Enter the discount given (%): ");
        double discountRate = kb.nextDouble();
        
        // Reversing the discount
        double originalAmount = currentPrice / (1 - (discountRate / 100));
        
        System.out.println("The original price before discount was: " + originalAmount);
    }
}