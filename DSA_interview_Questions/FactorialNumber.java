package DSA_interview_Questions;

import java.util.Scanner;

public class FactorialNumber {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num: ");
        int input = sc.nextInt();

        FactorialNumber fn = new  FactorialNumber();
        fn.findFactorial(input);
        sc.close();
    }



    void findFactorial(int num){
        int factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        System.out.println("factorial is: " + factorial);
    }
}
