import java.lang.*;
import java.util.Scanner;
class online
{
  public static void main(String agrs[])
 {
  Scanner nana=new Scanner(System.in);
  System.out.println("customer name");
  String customername=nana.next();
  System.out.println("product name");
  String productname=nana.next();
  System.out.println("price");
  double price=nana.nextDouble();
  System.out.println("quantity"); 
  int quantity=nana.nextInt();
  System.out.println("discount percentage");
  double discountpercentage=nana.nextDouble();
  
  double totalprice=price*quantity;
  
  double discountamount=totalprice*(discountpercentage / 100);

  double finalamount=totalprice-discountamount;

  System.out.println("\n--- BILL DETAILS ---");
  System.out.println("customer name is: " + customername);
  System.out.println("productname is: " + productname);
  System.out.println(" price is: " +  price);
  System.out.println("quantity is: " + quantity);
  System.out.println("discountpercentage is: " + discountpercentage);
  System.out.println("totalprice is: " + totalprice);
  System.out.println("discountamount is: " + discountamount);
  System.out.println("finalamount is: " + finalamount);

 }

}
  
  
 




 
 





















