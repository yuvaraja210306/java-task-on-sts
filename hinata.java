import java.lang.*;
import java.util.Scanner;
class sasuke
{
   public static void main(String args[])
  {
   Scanner sis=new Scanner(System.in);
   System.out.println("enter account holder name");
   String accountholder=sis.next();
   System.out.println("enter account number");
   String accountnumber=sis.next();
   System.out.println("enter current balance");
   double currentbalance=sis.nextDouble();
   System.out.println("enter deposit amount");
   double depositamount=sis.nextDouble();
   
   double newbalance = currentbalance + depositamount;


   System.out.println("accout holder is: " + accountholder);
   System.out.println("accout number is: " + accountnumber);
   System.out.println("current balance is: " + currentbalance);
   System.out.println("deposit amount is: " + depositamount);
   System.out.println("new balance is: " + newbalance);
   

   }
} 