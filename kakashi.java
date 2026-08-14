import java.lang.*;
import java.util.Scanner;
class minato
{
   public static void main(String args[])
  {
   Scanner brot=new Scanner(System.in);
   System.out.println("customer name");
   String customername=brot.next();
   System.out.println("food item");
   String fooditem=brot.next();
   System.out.println("price");
   double price=brot.nextDouble();
   System.out.println("quantity");
   int quantity=brot.nextInt();

  double total=price*quantity;


double gst5;
gst5=total*0.05;

double grandtotal;
grandtotal=total+gst5;

   System.out.println("customer name is: " + customername);
   System.out.println("food item is: " + fooditem);
   System.out.println(" price is: " +  price);
   System.out.println("quantity is: " + quantity);
   System.out.println("total is: " + total);
   System.out.println("gts is: " + gst5);
   System.out.println("grandtotal is: " + grandtotal);



   }
}