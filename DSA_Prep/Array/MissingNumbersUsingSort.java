package DSA_Prep.Array;

import java.util.Arrays;

public class MissingNumbersUsingSort {
     public static void main(String[] args) {
        int nums[] = { 10,11,13,16 };

        
        int expectedNumbers[]={10,12,13,14,15,16};
        int misssingNumbers[]={};
        Arrays.sort(nums);
        int min = nums[0];
        int max = nums[nums.length-1];

        for (int i = min; i <= max; i++) {
            boolean found = false;

            for (int num : nums) {
                if (num == i) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Missing: " + i);
            }
        }

    }
}
