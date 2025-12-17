
/**
 * Write a description of class black here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class black
{
   public static void main(String[] args)
   {
     Scanner obj = new Scanner(System.in);
     System.out.println("Enter your age:");
     int age = obj.nextInt();
     String tern = (age >= 18)?"Eligible" : "Not Eligible";
     System.out.println(tern);
     
     
     
     
    
     
     
   }
}