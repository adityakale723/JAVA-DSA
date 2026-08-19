package DSA_Prep.Loops.WhileLoop;

import java.util.Scanner;

//Calculate the sum of all even numbers from 1 up to n.
public class SumofCombineNumbers {
    public static void main(String[] args) {
        int num = 1;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        int sumOfEvenNumbers = 0;
        int sumOfOddNumbers = 0;
        
        
        while (num <= n) {
            if (num % 2 == 0) {
                sumOfEvenNumbers = num + sumOfEvenNumbers;

            }else{
                 sumOfOddNumbers = num + sumOfOddNumbers;
            }
            num++;
        }
        System.out.println("Sum of even numbers upto N is: " + sumOfEvenNumbers);
        System.out.println("Sum of odd numbers upto N is: " + sumOfOddNumbers);
        System.out.println("Sum of all Natural numbers upto N is: " + (sumOfOddNumbers+sumOfEvenNumbers));
        sc.close();
        ;
    }
}
