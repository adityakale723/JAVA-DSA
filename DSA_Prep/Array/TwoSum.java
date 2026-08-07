package DSA_Prep.Array;

import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {

        int[] arr = { 1, 3, 65, 4, 3, 7, 90, 54 };
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a target number:");
        int target = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == target) {
                    System.out.println("Inedxes: " + i + " " + j);
                    System.out.println(arr[i] + "+" + arr[j] + "=" + target);
                    found = true;
                    break;
                }

            }
            if (found == true) {
                break;
            }

        }
        if (found == false) {
            System.out.println("target not found");
        }
        sc.close();
    }

}
