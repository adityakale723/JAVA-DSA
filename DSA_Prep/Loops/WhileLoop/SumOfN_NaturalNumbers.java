package DSA_Prep.Loops.WhileLoop;

import java.util.Scanner;

//Calculate and print the sum of the first n natural numbers.
public class SumOfN_NaturalNumbers {
    public static void main(String[] args) {
        int num = 1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        int result =0;
        while(num<=n){
            result = num+result;
            num++;
        }
        System.out.println("Sum"+" = "+result);
        sc.close();;
    }
}
