import java.util.*;
class Functionfactorial {
   public static void printFactorialOfNumber(int n){
      int fact=1;
      for(int i=n;i>=1;i--){
         fact=fact*i;
        }
        System.out.println("Factorial of number is: "+fact);
        return;
   }
   public static void main(String args[]) {
      Scanner sc = new Scanner(System.in);
      int n=sc.nextInt();
      printFactorialOfNumber(n);
   }
}