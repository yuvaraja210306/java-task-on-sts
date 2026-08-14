
import java.util.Scanner;
class length 
{
   public static void main(String args[])
  {
   Scanner rai=new Scanner(System.in);
   System.out.println("enter length");
   int length=rai.nextInt();
   System.out.println("length  value is:"+length);
   System.out.println("enter width");
   int width=rai.nextInt();
   System.out.println("enter width is:"+width);
   
   double area=length*width;
   System.out.println("area is:"+area);
   double perimeter=2*(length+width);
	System.out.println("perimeter is:"+perimeter);
     
  }
}