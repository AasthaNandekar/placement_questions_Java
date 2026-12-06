import java.util.*;
class Functionsum {
   public static void printSumOfTwoNumbers(int a,int b){
      System.out.println("Sum of two numbers is: "+(a+b));
      return;
   }
   public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
      int a=sc.nextInt();
      int b=sc.nextInt();
      printSumOfTwoNumbers(a, b);
   }
}