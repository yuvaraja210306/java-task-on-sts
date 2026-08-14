import java.lang.*;
import java.util.Scanner;
class user 
 {
   public static void main(String args[])
  {
   Scanner nu=new Scanner(System.in);
    System.out.println("enter your name");
    String name=nu.next();
    System.out.println("enter your age");
    int age=nu.nextInt();
   System.out.println("my name is:"+name);
   System.out.println("my age is:"+age);
  }
 }