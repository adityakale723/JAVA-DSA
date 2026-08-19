package DSA_Prep.Array;

public class MissingNumber {

    public static void main(String[] args) {

        int nums[] = { 0, 1, 3, 4 };
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : nums) {
            actualSum = actualSum + num;
        }
        System.out.println(expectedSum - actualSum);

    }

}