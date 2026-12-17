package DSA_interview_Questions;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter A number: ");
        int input = sc.nextInt();

        ReverseNumber rn = new ReverseNumber();
        rn.reverseNum(input);

        sc.close();
    }

    void reverseNum(int num){
       int reverse = 0;
       while (num != 0) {
        int digit = num % 10; // get last digit
        reverse = reverse * 10 +digit; // build reverse number
        num = num / 10; // Remove last digit
       }
       System.out.println("Reversed Number: " + reverse);
    }
    
}
