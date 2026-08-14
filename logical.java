import java.util.Scanner;
class  logical
{
   public static void main(String arg[])
   {
    Scanner obj=new Scanner(System.in);
	System.out.println("enter your age");
	int age=obj.nextInt();
	System.out.println("enter your citizationship");
	String c=obj.next();
	if((age>=18)&&(c.equals("indian")))
		{
		 System.out.println("eligible to vote and citizen ship");
		}
	else
	{
	 System.out.println("not eligible to vote");
	 
	}
   }
}