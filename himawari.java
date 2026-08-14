import java.lang.*;
import java.util.Scanner;
class himawari
{
   public static void main(String args[])
  {
  Scanner ma=new Scanner(System.in);
  System.out.println("enter student name");
  String name=ma.next();
  System.out.println("enter javamark");
  int javamark=ma.nextInt();
  System.out.println("enter HTMLmark");
  int HTMLmark=ma.nextInt();
  System.out.println("enter CSSmark");
  int CSSmark=ma.nextInt();
int total=javamark+CSSmark+HTMLmark;
  int average = total/3;
  System.out.println("student name is:"+name);
  System.out.println("javamark is:"+javamark);
  System.out.println("HTMLmark is:"+HTMLmark);
  System.out.println("CSSmark is:"+CSSmark);
  System.out.println("total is:"+ total);
  System.out.println("average is:"+average);
  }
}