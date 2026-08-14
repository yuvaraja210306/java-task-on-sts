import java.util.Scanner;
class  elseif
{
   public static void main(String arg[])
 {
   Scanner obj=new Scanner(System.in);
    System.out.println("enter your mark");
   int a=obj.nextInt();
   
   if (a>=90 && a<=100)
   {
   System.out.println("first mark");
   }
   else if (a>=80 && a<=89)
   {
    System.out.println("secont mark");
   }
   else if (a>=70 && a<=79)
   {
    System.out.println("third mark");
   }
   else if (a>=60 && a<=69)
   {
    System.out.println("pass mark");
   }
   else
   {
    System.out.println(" below60fail");
   }
  
 }
}