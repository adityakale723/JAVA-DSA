package DSA_Prep.Loops.WhileLoop;

import java.util.Scanner;

//Calculate the sum of all odd numbers from 1 up to n.
public class SumOfOddNumbers {
   public static void main(String[] args) {
        int num = 1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        int result = 0;
        while (num<=n) {
            if (num%2==1) {
                result = num+result;
                
            }
            num++;
        }
        System.out.print("Sum of odd numbers upto N is: "+result);
        sc.close();;
    }
}
