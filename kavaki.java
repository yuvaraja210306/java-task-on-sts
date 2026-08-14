import java.lang.*;
import java.util.Scanner;
class kavaki
{
   public static void main(String args[])
  {
  Scanner am=new Scanner(System.in);
   System.out.println("enter product name");
   String name=am.next();
   System.out.println("enter product piece");
  double productprice = am.nextDouble();
   System.out.println("enter quality");
   int quality=am.nextInt();
   // calculate; total amount=price*quality
   double totalamount= productprice*quality;
   
   System.out.println("product name is:"+name);
   System.out.println("productprice is:"+productprice);
   System.out.println("quality is:"+quality);
   System.out.println("totalamount=productprice*quality is:"+ productprice * quality);
  }
}