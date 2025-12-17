
/**
 * Write a description of class triangle here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class triangle
{
   public static void main(String[]args)
   {
       for(int i=5;i>=1;i--)
       {
           for(int k = 1;k <= 5-i ; k++)
           {
               System.out.print(" ");
           }
           
           
            for (int j=1;j<=i;j++)
           System.out.print(i);
           
           
       }
   }
}