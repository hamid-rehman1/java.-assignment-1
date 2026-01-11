import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        
        System.out.print("Enter marks obtained: ");
        float marksGot = reader.nextFloat();
        
        System.out.print("Enter total marks: ");
        float maxMarks = reader.nextFloat();
        
        // Percentage calculation
        float result = (marksGot / maxMarks) * 100;
        
        System.out.println("The calculated percentage is: " + result + "%");
    }
}