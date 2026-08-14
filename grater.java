import java.util.Scanner;
class  grater
{
  public static void main(String arg[])
  {
   Scanner obj=new Scanner(System.in);
   System.out.println("enter your mark");
   int b=obj.nextInt();
   if (b>=80&&b<=90)
   {
    System.out.println("it first");
   }
   else if(b>=70&&b<=80)
   {
    System.out.println("it second");
   }
   else if(b>=60&&b<=70)
   {
    System.out.println("it third");
   }
   else
   {
    System.out.println("below50 is fail");
   }
  
  }
}