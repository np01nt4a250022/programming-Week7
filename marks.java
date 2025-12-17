
/**
 * Write a description of class marks here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class marks
{
   public static void main(String[] args)
   {
      Scanner sc = new Scanner(System.in); 
      System.out.println("Enter the student's marks:");
      int marks = sc.nextInt();
      if(marks>=40)
      {
          System.out.println("The student has passed");
      }
      else
      {
          System.out.println("The stident has failed");
      }
   }
}