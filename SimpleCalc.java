import java.util.*;
class SimpleCalc
{
 public static void main (String args[])
 {
  Scanner var = new Scanner(System.in);
  System.out.print("Enter a symbol from +,-,*,/,% : ");
  String a = var.next();
  System.out.print("Enter the 1st number: ");
  float b = var.nextFloat();
  System.out.print("Enter the 2nd number : ");
  float c = var.nextFloat();
  switch(a)
  {
   case "+":
   {
    float sum = b+c;
    System.out.print(b+" + "+c+" = "+sum);
    break;
   }
   case "-":
   {
    float diff = b-c;
    System.out.print(b+" - "+c+" = "+diff);
    break;
   }
   case "*":
   {
    float pdt = b*c;
    System.out.print(b+" x "+c+" = "+pdt);
    break;
   }
   case "/":
   {
    float quo = b/c;
    System.out.print(b+" / "+c+" = "+quo);
    break;
   }
   case "%":
   {
    float modu = b%c;
    System.out.print(b+" % "+c+" = "+modu);
    break;
   }
   default:
   {
    System.out.print("UNKNOWN OPERATION!");
   }
  }
 }
}
   