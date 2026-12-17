package DSA_interview_Questions;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter a num: ");
        String input = sc.next();

        ReverseString fs = new  ReverseString();
        fs.reverse(input);
        sc.close();
    }


       void reverse(String word){
        String name = "";
            for (int i = word.length()-1; i >=0; i--) {
                name =name + word.charAt(i);
            }
            System.out.println("Reversed Word: "+name);
      }
      

    
}
