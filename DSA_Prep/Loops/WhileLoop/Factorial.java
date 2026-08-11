package DSA_Prep.Loops.WhileLoop;

import DSA_Prep.MyUtils.Number;
import java.util.Scanner;

//Calculate and print the factorial of a given number.
public class Factorial {
    public static void main(String[] args) {

        Number myNumber = new Number();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        int result = myNumber.factorial(n);

        System.out.println("Factorial of N is: " + result);
        sc.close();
        ;
    }
}
