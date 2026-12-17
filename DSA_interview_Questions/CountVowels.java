package DSA_interview_Questions;

import java.util.Scanner;

public class CountVowels {
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num: ");
        String input = sc.next();

        CountVowels fs = new  CountVowels();
        fs.countVowels(input);
        sc.close();

    }

    void countVowels(String str){
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i)== 'a' || str.charAt(i)== 'e' || str.charAt(i)== 'i' || str.charAt(i)=='o' || str.charAt(i)=='u') {
               count = count+1;
            }
        }
        System.out.println("Number of vowels: "+ count);
    }
}
