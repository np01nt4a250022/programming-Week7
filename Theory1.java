
/**
 * Write a description of class Theory1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Theory1 extends Theory
{
    void result()
    {
        System.out.println("This is a child Class");
    }
    public static void main(String[] args)
    {
        //1.
        Theory obj1 = new Theory();
        obj1.explain();
        
        //2
        Theory1 obj = new Theory1();
        obj.result();
        obj.explain(); //3
    }
}