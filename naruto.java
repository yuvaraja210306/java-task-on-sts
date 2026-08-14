import java.lang.*;
import java.util.Scanner;
class student
{
  public static void main(String args[])
 {
  Scanner mm=new Scanner(System.in);
   System.out.println("enter student name");
   String name=mm.next();
   System.out.println("enter student age");
   int age=mm.nextInt();
   System.out.println("gender");
   String gender=mm.next();
   System.out.println("enter college name");
   String collegename=mm.next();
  System.out.println("student name is:"+name);
  System.out.println("student age is:"+age);
  System.out.println("gender is:"+gender);
  System.out.println("college name is:"+collegename);
  
 }
}