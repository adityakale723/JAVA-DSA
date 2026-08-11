package DSA_Prep.Loops.WhileLoop;
// Find and print the product of all digits of a given number.

import java.util.Scanner;

public class ProductOfNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        int product = 1;

        while (n>0) {

            int digit = n%10;//here we remove the last digit of a number
            product= product*digit;
            n=n/10;
            
        }

        System.out.print("Product is: "+product);
        sc.close();
    }
}
