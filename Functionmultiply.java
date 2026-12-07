import java.util.*;
class Functionmultiply {
   public static void printProductOfTwoNumbers(int a,int b){
      System.out.println("Product of two numbers is: "+(a*b));
      return;
   }
   public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
      int a=sc.nextInt();
      int b=sc.nextInt();
      printProductOfTwoNumbers(a, b);
   }
}