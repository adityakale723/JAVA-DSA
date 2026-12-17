package DSA_interview_Questions;

import java.util.Scanner;

public class CheckPrimeNumber {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a numeber: ");
        int input = sc.nextInt();

        CheckPrimeNumber pm = new CheckPrimeNumber();
        pm.checkPrime(input);
    }

    void checkPrime(int num){
        
        if (num <= 1) {
            System.out.println("number is not prime " + num);
            return ;
        }

        boolean isPrime = true;

        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                isPrime = false;
            }
        }

        if (isPrime) {
            System.out.println("number is prime: " + num);
        }else{
            System.out.println("number is not prime " + num);
        }





    }
 

}
