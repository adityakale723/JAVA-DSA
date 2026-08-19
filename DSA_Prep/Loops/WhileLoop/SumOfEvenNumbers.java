package DSA_Prep.Loops.WhileLoop;

import java.util.Scanner;

//Calculate the sum of all even numbers from 1 up to n.
public class SumOfEvenNumbers {
    public static void main(String[] args) {
        int num = 0;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        int result = 0;
        int itterationCount = -1;

        while (num <= n) {
             itterationCount++;
            if (num % 2 == 0) {
                result = num + result;
            }
            num++;
        }

        // while (num <= n) {

        //     itterationCount++;

        //     result = result + (num);
        //     num = num + 2;

        // }
        System.out.println(itterationCount);

        System.out.print("Sum of even numbers upto N is: " + result);
        sc.close();
        ;
    }
}
