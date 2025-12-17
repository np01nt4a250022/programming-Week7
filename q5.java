
/**
 * Write a description of class q5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class q5
{
    public static void main(String[] args)
    {
        String[] name = {"Saroj","Sushant","Ujjwal","Rabina","Sandesh"};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the new name");
        String newname = sc.next();
        name[4]="Uden";
        for(int i=0;i<name.length;i++)
        {
            System.out.println(name[i]);
        }
        
    }
}