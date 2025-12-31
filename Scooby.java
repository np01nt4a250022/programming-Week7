
/**
 * Write a description of class Scooby here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Scooby extends dogs
{
    int id;
    
    
    
    public static void main(String[] args)
    {
        Scooby obj = new Scooby();
        obj.name = "scooby do-bi-doo";
        obj.color = "brown";
        obj.id = 1;
        
        obj.bark();
    }
}