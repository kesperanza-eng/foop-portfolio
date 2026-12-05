import java.util.Scanner;

public class Esperanza{
    public static void main(String []args){
        
        
        
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String borrower = sc.nextLine();
        
        System.out.print("Enter a type: ");
        char type = sc.next().charAt(0);
        
        sc.nextLine();
        
        System.out.print("Enter Days Overdue: ");
        int daysOverdue = sc.nextInt();
        
        
        double ratePerDay;
        if (type == 'R'){
            ratePerDay = 20.00;
        }else if (type == 'F'){
            ratePerDay = 10.00;
        }else{
            ratePerDay = 5.00;
        }
        
        double fine = daysOverdue * ratePerDay;
        
        String borrowing;
        if (fine >= 100.00){
            borrowing = "Suspended";
            
        }else{
            borrowing = "Allowed";
        }
        
        System.out.println("Borrower: " + borrower);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        System.out.println("Borrowing: " + borrowing);
        
        sc.close();
        
        
        
        
    }
    
    
}