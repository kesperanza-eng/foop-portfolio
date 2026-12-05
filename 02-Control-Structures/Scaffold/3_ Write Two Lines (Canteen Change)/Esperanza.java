import java.util.Scanner;

public class Esperanza {
    public static void main(String []args){
        
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your price: ");
        double price =sc.nextDouble();
        
        sc.nextLine();
        
        System.out.print("Enter the quantity: ");
        int quantity = sc.nextInt();
        
        sc.nextLine();
        
        System.out.print("Enter your cash: ");
        double cash = sc.nextDouble();
        
        double total = price * quantity;
        double change = cash - total;
        
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
        
        sc.close();
    }
}