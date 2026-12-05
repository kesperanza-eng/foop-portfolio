import java.util.Scanner;

public class Esperanza{
    public static void main (String []args){
        
        final int SCHOOL_DAYS = 5;
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter you name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter your allowance ");
        double weekly = sc.nextDouble();
        
        double daily = weekly / SCHOOL_DAYS;
        
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance: P%.2f%n", weekly);
        System.out.printf("Daily Allowance: P%.2f%n", daily);
        
    }
}