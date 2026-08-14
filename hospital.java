import java.lang.*;
import java.util.Scanner;
class Registration
{
  public static void main(String agrs[])
 {
  Scanner pop=new Scanner(System.in);
  System.out.println("patient name");
  String patientname=pop.next();
  System.out.println("age");
  int age = pop.nextInt();
  System.out.println("gender");
  String gender=pop.next();
  System.out.println("disease");
  String disease=pop.next();
  System.out.println("doctor name");
  String doctorname=pop.next();
  System.out.println("consultation fee");
  int consultationfee = pop.nextInt();

  System.out.println("---Hospital Registration---");
  System.out.println("patient name is:"+patientname);
  System.out.println("age is:"+age);
  System.out.println("disease is:"+disease);
  System.out.println("doctor name is:"+doctorname);
  System.out.println("consultation fee is:"+consultationfee);

 }

}
