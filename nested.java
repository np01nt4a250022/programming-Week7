
/**
 * Write a description of class nested here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class nested
{
   public static void main(String[] args)
   {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter a number");
       int num =sc.nextInt();
       if(num%3==0)
       {
           if(num%5==0)
           {
               System.out.println("The number is divisible by both");
           }
       }
        
   }
}