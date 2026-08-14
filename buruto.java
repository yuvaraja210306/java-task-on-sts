import java.lang.*;
import java.util.Scanner;
class employee
{
  public static void main(String args[])
 {
  Scanner ni=new Scanner(System.in);
   System.out.println("enter employee Id");
   double emplid=ni.nextDouble();
   System.out.println("enter employee name");
   String name=ni.next();
   System.out.println("enter department");
   String department=ni.next();
   System.out.println("enter Salary");
    int salary=ni.nextInt();
  System.out.println("employee id is:"+emplid);
  System.out.println("employee name is:"+name);
  System.out.println("department is:"+department);
  System.out.println("salary is:"+salary);
  
 }
}