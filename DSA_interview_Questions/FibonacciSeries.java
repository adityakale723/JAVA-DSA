package DSA_interview_Questions;

import java.util.Scanner;

public class FibonacciSeries {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num: ");
        int input = sc.nextInt();

        FibonacciSeries fs = new  FibonacciSeries();
        fs.series(input);
        sc.close();
    }


    void series(int num){
        int first = 0;
        System.out.print(first+ ", ");
        int second = 1;
        System.out.print(second+ ", ");
        int newNum ;

        for (int i = 2; i < num; i++) {
            newNum = first + second;
            System.out.print(newNum+ ", ");
            first = second;
            second = newNum;

        }
    }

}
