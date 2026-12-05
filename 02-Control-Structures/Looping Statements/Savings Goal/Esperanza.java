import java.util.Scanner;

public class Esperanza{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter here: ");
        String item = sc.nextLine();
        
        System.out.print("Enter the price: ");
        double price = sc.nextDouble();
        
        System.out.print("Enter your savings: ");
        double weeklySavings =sc.nextDouble();
        
        double totalSaved = 0;
        int weeks = 0;
        
        
        while(totalSaved < price){
            weeks++;
            totalSaved += weeklySavings;
            System.out.printf("Week %d: P%.2f%n", weeks,totalSaved);
            
        }
        double extra = totalSaved - price;
     
        System.out.println("Item: " + item);
        System.out.println("Weeks Needed: " + weeks);
        System.out.printf("Extra Money: P%.2f%n", extra);
        
        sc.close();
     
        
    }
}