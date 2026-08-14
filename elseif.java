import java.util.Scanner;
class  ifelse
{
  public static void main(String arg[])
  {
	  Scanner obj=new Scanner(System.in);
	  System.out.println("enter a value");
	  int value=obj.nextInt();
  if(value>=0)
  {
   System.out.println("its positive");
  }
  else
  {
   System.out.println("its negative");
  }
  }
}
