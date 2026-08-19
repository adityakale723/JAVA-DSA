package DSA_Prep.Array;

import DSA_Prep.Array.TestCase.TestCase;

import java.util.Arrays;

// Leetcode 26
class Solution {

    public int removeDuplicates(int[] nums) {

        int j = 0;

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] != nums[j]) {
                j++;
                nums[j] = nums[i];
            }
        }

        return j + 1;
    }
}

public class RemoveDuplicatesTest {

    public static void main(String[] args) {

        TestCase test1 = new TestCase(
                new int[]{1},
                1,
                new int[]{1},
                true);

        TestCase test2 = new TestCase(
                new int[]{0, 0, 1, 1, 2, 2, 3, 3, 4},
                5,
                new int[]{0, 1, 2, 3, 4},
                true);

        TestCase test3 = new TestCase(
                new int[]{1, 1, 1, 1},
                1,
                new int[]{1},
                true);

        TestCase[] testCases = new TestCase[]{test1, test2, test3};

        Solution solution = new Solution();

        for (TestCase testCase : testCases) {

            int output = solution.removeDuplicates(testCase.input);

            int[] actualArray = Arrays.copyOf(testCase.input, output);

            if (output == testCase.expectedCount && Arrays.equals(actualArray, testCase.expectedArray)) {

                System.out.println("TestCase Pass");

            } else {

                System.out.println("TestCase Failed");
            }
        }
    }
}