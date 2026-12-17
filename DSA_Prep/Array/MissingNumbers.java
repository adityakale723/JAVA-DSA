package DSA_Prep.Array;

public class MissingNumbers {

    public static void main(String[] args) {
        int nums[] = { 14, 10, 12, 15, 11 };

        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {

            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }

       

        int expectedSum = 0;
        int actualSum = 0;

        for (int i = min; i <= max; i++) {
            expectedSum = expectedSum + i;
        }

        for (int num : nums) {
            actualSum = actualSum + num;
        }

        int missingNumber = expectedSum - actualSum;

        System.out.println("Missing Number: " + missingNumber);
    }
}