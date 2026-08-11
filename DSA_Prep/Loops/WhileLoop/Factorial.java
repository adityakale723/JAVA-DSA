package DSA_Prep.Loops.WhileLoop;

import java.util.Scanner;

//Calculate and print the factorial of a given number.
public class Factorial {
    public static void main(String[] args) {
         
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        int num = 1;
        int result = 1;

        while(num<=n){
            result = num*result;
            num++;
        }

System.out.println("Factorial of N is: "+ result);
sc.close();;
    }
}
