
/**
 * Write a description of class pigeon here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class pigeon extends Bird
{
    void steerinnature()
    {
        
    }
    
    public static void main(String[] args)
    {
        pigeon obj = new pigeon();
        obj.fly();//called the method from Aves class
        obj.eat();//called the method fromzbirds class
        obj.steerinnature();//called its own method
    }
}