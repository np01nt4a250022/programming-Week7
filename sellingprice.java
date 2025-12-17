
/**
 * Write a description of class sellingprice here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class sellingprice
{
    public static void main(String[] args)
    {
        float mp=5000f;
        String category= "B";
        char ch = category.toLowerCase().charAt(0);
        if (ch == 'a')
        {
            System.out.println("Discount=60%");
        }
        else if (ch == 'b')
        {
            System.out.println("Discount=40%");
        }
        else if (ch == 'c')
        {
            System.out.println("Discount=50%");
        }
        else if (ch == 'd')
        {
           System.out.println("Discount=60%");
        }
    }
    
}