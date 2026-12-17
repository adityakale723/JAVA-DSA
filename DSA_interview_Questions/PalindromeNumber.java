package DSA_interview_Questions;

import java.util.Scanner;

public class PalindromeNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num: ");
        int input = sc.nextInt();

        PalindromeNumber pn = new  PalindromeNumber();
        pn.checkPalindrome(input);
        sc.close();
    }



    void checkPalindrome(int num){
        int original = num;
       int revNum = 0;
       while (num != 0) {
            int digit = num % 10;
            revNum = revNum * 10 + digit;
            num = num / 10;
       }
       if (original == revNum) {
        System.out.print(original+" = ");
        System.out.println(revNum);
        System.out.println("Number is palindrome: " + original);
       }else{
        System.out.print(original+" != ");
        System.out.println(revNum);
        System.out.println("num is not Palindrome: " + original);
       }
    }
}
