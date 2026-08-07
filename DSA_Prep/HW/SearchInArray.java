package DSA_Prep.HW;

import java.util.Scanner;

public class SearchInArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        int[] arr = {1, 62, 52, 97, 2, 15, 86};

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Number exists in the array.");
        } else {
            System.out.println("Number not found in the array.");
        }

      sc.close();  
    }
}