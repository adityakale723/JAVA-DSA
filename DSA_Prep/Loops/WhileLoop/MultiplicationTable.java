package DSA_Prep.Loops.WhileLoop;

import java.util.Scanner;

//Print the multiplication table of a given number from n × 1 to n × 10.
public class MultiplicationTable {
    public static void main(String[] args) {
        
        int num = 1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        while (num<=10) {
            int table = num*n;
            System.out.println(table);
            num++;
        }
        sc.close();
    }
}
