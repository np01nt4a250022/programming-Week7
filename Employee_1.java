
/**
 * Write a description of class Employee_1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Employee_1
{
   public static void main(String[] args)
   {
       Employee Ruby = new Employee();
       Employee Eren = new Employee();
       Employee Mikasa = new Employee();
       
       
       Ruby.id=1;
       Ruby.name="Ruby Rai";
       Ruby.salary=25000;
       
       Eren.id=2;
       Eren.name="Eren Yeager";
       Eren.salary=45000;
       
       Mikasa.id=3;
       Mikasa.name="Mikasa Ackerman";
       Mikasa.salary=60000;
       
       System.out.println("Id:"+Ruby.id);
       System.out.println("Full Name"+Ruby.name);
       System.out.println("Salary"+Ruby.salary);
       
       System.out.println("Id:"+Eren.id);
       System.out.println("Full Name"+Eren.name);
       System.out.println("Salary"+Eren.salary);
       
       System.out.println("Id:"+Mikasa.id);
       System.out.println("Full Name"+Mikasa.name);
       System.out.println("Salary"+Mikasa.salary);
       
       int a =Ruby.salary;
       
       if(Eren.salary>a)
       {
           a=Eren.salary;
       }
       if(Mikasa.salary>a)
       {
           a=Mikasa.salary;
       }
       System.out.println("Highest salary:"+ a);
       if(Mikasa.salary ==a)
       { 
           System.out.println("Full Name:"+Mikasa.name);
           System.out.println("Salary:"+Mikasa.salary);
    
       }
       
       
   }
}