import java.lang.*;
import java.util.Scanner;
class busticket
{
  public static void main(String args[])
 {
  Scanner min=new Scanner(System.in);
  System.out.println("patient name");
  String patientname=min.next();
  System.out.println("from");
  String from=min.next();
  System.out.println("to");
  String to=min.next();
  System.out.println("number of tickets");
  int numberoftickets=min.nextInt();
  System.out.println("ticket price");
  int ticketprice=min.nextInt();
  double totalcost=numberoftickets*ticketprice;
   System.out.println("---bus ticket---");
  System.out.println("patient name is:"+patientname);
  System.out.println("from is:"+from);
  System.out.println("to is:"+to);
  System.out.println("number of tickets is:"+numberoftickets);
  System.out.println("ticket price is:"+ticketprice);
  System.out.println("total cost is:"+totalcost);
 } 
}