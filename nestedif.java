import java.util.Scanner;
class  nestedif
{
   public static void main(String arg[])
 {
   Scanner obj=new Scanner(System.in);
   System.out.println("enter your a username");
   String username=obj.next();
   if(username.equals("riwan"))
   {
    System.out.println("username:correct");
	System.out.println("enter your a password");
	     int password=obj.nextInt();
			if(password.equals(3))
			{
			 System.out.println("login successfull");
			}
			else
			{
			 System.out.println("password invalid");
			}
   }
	else
	{
	 System.out.println("username invalid");
	}
   
 }
}