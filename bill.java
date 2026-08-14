import java.lang.*;
import java.util.Scanner;
class electricity
{
  
  public static void main(String agrs[])
 {
  Scanner jok=new Scanner(System.in);

  System.out.println("enter consumer name");
  String consumername=jok.next();

  System.out.println("enter previous reading");
  int previosreading=jok.nextInt();

  System.out.println("enter current reading");
  int currentreading=jok.nextInt();

  System.out.println("enter cost per unit");
  double costperunit=jok.nextInt();

  int unitsconsumed = currentreading - previosreading;
  double totalbill= unitsconsumed * costperunit;

  System.out.println("consumer name is:"+ consumername);
  System.out.println("previous reading is:"+ previosreading);
  System.out.println("current reading is:"+ currentreading);
  System.out.println("units consumed is:"+ unitsconsumed);
  System.out.println("cost per unit is:"+ costperunit);
  System.out.println("total bill is:"+ totalbill);
  
 }

}