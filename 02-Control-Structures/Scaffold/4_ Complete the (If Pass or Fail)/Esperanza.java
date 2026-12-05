import java.util.Scanner;

public class Esperanza{
    public static void main(String []args){
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter your grade: ");
        int grade = sc.nextInt();
        
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        if (grade >= 75){
            System.out.println("Remarks: Passed");
        
        } else {
            System.out.println("Remarks: Failed");
        }
        
        sc.close();
        
        
    }
}