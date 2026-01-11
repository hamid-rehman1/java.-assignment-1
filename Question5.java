import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        System.out.print("Enter Voltage (V): ");
        double v = console.nextDouble();
        
        System.out.print("Enter Current (A): ");
        double a = console.nextDouble();
        
        // Power (Watts) = Volts * Amps
        double power = v * a;
        
        System.out.println("Total Power Consumption: " + power + " Watts");
    }
}