
/**
 * Write a description of class switches here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class switches
{
    public static void main(String[] args)
    {
        String day = "friday";
        switch(day)
        {
            case "sunday":System.out.println("sunday");break;
            case "monday":System.out.println("monday");break;
            case "tuesday":System.out.println("tuesday");break;
            case "wednesday":System.out.println("wednesday");break;
            case "thursday":System.out.println("thursday");break;
            case "friday":System.out.println("friday");break;
            case "saturday":System.out.println("saturday");break;
            default:System.out.println("Not in any cases");
        }
    }
}