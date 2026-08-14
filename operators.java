import java.util.Scanner;
class  operators
{
    public static void main(String arg[])
  {
   Scanner obj=new Scanner(System.in);
   System.out.println("--operators--");
   int a=20;
   int b=80;
   System.out.println("enter sum");
   int sum=obj.nextInt();
   System.out.println("sum:"+(a+b));
   System.out.println("enter diff");
   System.out.println("diff:"+(a-b));
   System.out.println("enter mult");
   System.out.println("mult:"+(a*b));
   System.out.println("enter divi");
   System.out.println("divi:"+(a/b));
   System.out.println("enter mod");
   System.out.println("mod:"+(a%b));
  }
}