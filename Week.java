import java.util.*;
class Week
{
 public static void main (String args[])
 {
  Scanner var = new Scanner(System.in);
  System.out.print("Enter a number from 1-7 : ");
  int a = var.nextInt();
  switch(a)
  {
   case 1:
   {
    System.out.print("Sunday");
   }
   case 2:
   {
    System.out.print("Monday");
   }
   case 3:
   {
    System.out.print("Tuesday");
   }
   case 4:
   {
    System.out.print("Wednesday");
   }
   case 5:
   {
    System.out.print("Thursday");
   }
   case 6:
   {
    System.out.print("Friday");
   }
   case 7:
   {
    System.out.print("Saturday");
   }
   default:
   {
    System.out.print("ERROR!");
   }
  }
 }
}
   