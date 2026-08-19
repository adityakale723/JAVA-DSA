package DSA_Prep.Loops.WhileLoop;

import java.util.Scanner;

//Calculate and print the sum of the first n natural numbers.
public class SumOfN_NaturalNumbers {
    public static void main(String[] args) {
        int number = 1;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int nth = sc.nextInt();

        int result =0;

        while(number<=nth){
            result = number+result;
            number++;
        }
        System.out.println("Sum"+" = "+result);
        sc.close();;
    }
}
