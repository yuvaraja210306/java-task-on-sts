import java.lang.*;
import java.util.Scanner;
class collegesystem
{
   public static void main(String args[])
 {
    Scanner abc = new Scanner(System.in);
   System.out.println("student name");
   String studentname=abc.next();
   System.out.println("father name");
   String fathername=abc.next();
   System.out.println("mobile number");
   int mobilenumber=abc.nextInt();
   System.out.println("email");
   String email=abc.next();
   System.out.println("age");
   int age=abc.nextInt();
   System.out.println("genter");
   String genter=abc.next();
   System.out.println("course name");
   String coursename=abc.next();
   System.out.println("tenth mark");
   int tenthmark=abc.nextInt();
   System.out.println("twelfth mark");
   int twelfthmark=abc.nextInt();
   System.out.println("admission fee");
   int admissionfee=abc.nextInt();
   System.out.println("tuition fee");
   int tuitionfee=abc.nextInt();
   double totalfees= admissionfee+tuitionfee;
   float scholarship = 10%;  
int mark460 = 460;
if (mark460 > 450) 
{
    System.out.println("Eligible for scholarship");
}
 

   double finalfeetopay=totalfees-scholarship;
   
   System.out.println("---- college admission----");
   System.out.println("student name is:"+studentname);
   System.out.println("father name is:"+fathername);
   System.out.println("student name is:"+studentname);
   System.out.println("mobile number is:"+mobilenumber);
   System.out.println("email is:"+email);
   System.out.println("age is:"+age);
   System.out.println("genter is:"+genter);
   System.out.println("course name is:"+coursename);
   System.out.println("tenthth mark is:"+tenthmark);
   System.out.println("twelfth mark is:"+twelfthmark);
   System.out.println("admission fee is:"+admissionfee);
   System.out.println("tuition fee is:"+tuitionfee);
   System.out.println("totalfees is:"+totalfees);
   System.out.println("scholarship is:"+scholarship);
   System.out.println("final fee to pay is:"+finalfeetopay);
   
 
 }

}