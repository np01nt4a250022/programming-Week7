
/**
 * Write a description of class Book_2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Book_2
{
    public static void main(String[] args)
    {
        Rectangle side_1=new Rectangle();
        Rectangle side_2=new Rectangle();
        
        side_1.length=2;
        side_1.breadth=1;
        side_1.area= side_1.length * side_1.breadth;
        
        
        System.out.println("length:"+ side_1.length);
        System.out.println("breadth:"+ side_1.breadth);
        System.out.println("Area:"+ side_1.area);
        
        side_2.length=4;
        side_2.breadth=5;
        side_2.area= side_2.length * side_2.breadth;
        
        System.out.println("length:"+ side_2.length);
        System.out.println("breadth:"+ side_2.breadth);
        System.out.println("Area:"+ side_2.area);
        
    }
}