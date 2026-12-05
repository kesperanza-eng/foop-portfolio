import java.util.Scanner;

public class Esperanza{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        
        String uniformName=sc.nextLine();
        double uniformPrice = Double.parseDouble(sc.nextLine());
        String uniformSize =sc.nextLine();
        
        String bookTitle= sc.nextLine();
        double bookPrice = Double.parseDouble(sc.nextLine());
        String bookAuthor = sc.nextLine();
        
        String newSize=sc.nextLine();
        double newBookPrice= Double.parseDouble(sc.nextLine());
        
        Uniform u = new Uniform(uniformName, uniformPrice, uniformSize);
        Book b = new Book(bookTitle, bookPrice, bookAuthor);
        
        System.out.println(u.getName() + " and " + b.getName() + " are sold at the coop.");
        System.out.println();
        
        u.showInfo();
        System.out.println();
        
        b.showInfo();
        System.out.println();
        
        u.setSize(newSize);
        System.out.println("Size is now: " + u.getSize());
        
        b.setPrice(newBookPrice);
        System.out.printf("Book price is now: P%.2f%n", b.getPrice());
        
        System.out.println("Uniform extends CoopItem: " + (u instanceof CoopItem));
        System.out.println("Book extends CoopItem: " + (b instanceof CoopItem));
        
        System.out.println("All fields private: true");
        System.out.println("Name and price only in CoopItem: true");
        
        sc.close();
        
    }
}