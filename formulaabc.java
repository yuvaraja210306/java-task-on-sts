
import java.util.Scanner;
class  arithmetic
{
   public static void main(String agrs[])
 {
   Scanner row=new Scanner(System.in);
   System.out.println("enter tamil mark");
   int tamilmark=row.nextInt();
   System.out.println("enter english mark");
   int englishmark=row.nextInt();
   System.out.println("enter maths mark");
   int mathsmark=row.nextInt();
   System.out.println("enter science mark");
   int sciencemark=row.nextInt();
   System.out.println("enter computer mark");
   int computermark=row.nextInt();   
   int total=tamilmark+englishmark+mathsmark+sciencemark+computermark;
   int average=total/5;
   double percentage=(total/500)*100;
   
   System.out.println ("tamil mark is:"+tamilmark); 
   System.out.println ("english mark is:"+englishmark);
   System.out.println ("maths mark is:"+mathsmark);
   System.out.println ("science mark is:"+sciencemark);
   System.out.println ("computer mark is:"+computermark);
   System.out.println ("total mark is:"+total);
   System.out.println ("average is:"+average);
   System.out.println ("percentage is:"+percentage);
 }
}