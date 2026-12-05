import java.util.Scanner;

public class Esperanza{
    public static void main(String [] args){
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter your grade betch: ");
        int grade1 = sc.nextInt();
        
        sc.nextLine();
        
        System.out.print("Enter your grade betch: ");
        int grade2 = sc.nextInt();
        
        sc.nextLine();
        
        System.out.print("Enter your grade betch: ");
        int grade3 = sc.nextInt();
        
        sc.nextLine();
        
        System.out.print("Enter your grade betch: ");
        int grade4 = sc.nextInt();
        
        double average = (double)(grade1 + grade2 + grade3 + grade4)/4.0;
         
        
        String Descriptor;
        if (average >= 90){
            Descriptor = "Outstanding";
            
        }else if (average >= 85){
            Descriptor = "Very Satisfactory";
            
        }else if (average >= 80){
            Descriptor = "Satisfactory";
            
        }else if (average >= 75){
            Descriptor = "Fairly Satisfactory";
            
        }else {
            Descriptor = "Did Not Meet Expectations";
        }
        
        System.out.println(Descriptor);
        
        String Remarks;
        if (average >= 75){
            Remarks = "Passed";
            
        }else{
            Remarks = "Failed";
            
        }
        
        String Honor;
        
        if (average >= 98){
            Honor = "With Highest Honors";
        }else if (average >= 95){
            Honor = "With High Honors";
        }else if (average >= 90){
            Honor = "With Honors";
        }else{
            Honor = "None";
        }
        
       System.out.println("Name: " + name);
       System.out.printf("Average: %.2f%n", average);
       System.out.println("Descriptor: " + Descriptor);
       System.out.println("Remarks: " + Remarks);
       System.out.println("Honor: " + Honor);
       
       sc.close();
        
        
    }
}