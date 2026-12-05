import java.util.Scanner;

public class Esperanza{
    public static void main(String []args){
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a meal number: ");
        int mealNumber = sc.nextInt();
        
        sc.nextLine();
        
        System.out.print("Enter a quantity: ");
        int quantity = sc.nextInt();
        
        String meal = "";
        double price;
        
        switch (mealNumber){
            case 1:
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                price = 0;
            
        }
           
             
            if (mealNumber >= 1 && mealNumber <=4){
                
                double total = price * quantity;
       
                System.out.println("Meal: " + meal);
                System.out.printf("Price: P%.2f%n" , price);
                System.out.println("Quantity: " + quantity);
                System.out.printf("Total: P%.2f%n", total);
                
                
            }else{
                System.out.println("Invalid Meal Number");
            }
            
            sc.close();
        
        
    }
}