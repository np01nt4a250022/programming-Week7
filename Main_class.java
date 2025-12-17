
/**
 * Write a description of class Main_class here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main_class
{
    public static void main(String[] args)
    {
        Book Mathematics = new Book();
        Book Science = new Book();
        
        Mathematics.title="Grade 10 mathematics";
        Mathematics.author="Divya Bajracharya";
        Mathematics.price=520;
        
        Science.title="Grade 10 science";
        Science.author="James Aurthur";
        Science.price=540;
        
        System.out.println("Title:"+Mathematics.title);
        System.out.println("Author:"+Mathematics.author);
        System.out.println("Price:"+Mathematics.price);
        System.out.println("Title:"+Science.title);
        System.out.println("Author:"+Science.author);
        System.out.println("Price:"+Science.price);
        
    }
}