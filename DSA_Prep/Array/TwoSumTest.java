package DSA_Prep.Array;

import java.util.Arrays;
import java.util.HashMap;
import DSA_Prep.Array.TestCase.TestCase;

//Leetcode 1
class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }

            map.put(nums[i], i);
        }

        return new int[] {};
    }
}

// class TestCase{

// int[] input;
// int [] expectedOutPut;
// int target;

// TestCase(int[]input,int target,int[]expectedOutPut){

// this.target = target;
// this.input=input;
// this.expectedOutPut=expectedOutPut;
// }

// }

public class TwoSumTest {

    public static void main(String[] args) {

        TestCase test1 = new TestCase(
                new int[] { 2, 7, 11, 15 },
                9,
                new int[] { 0, 1 });

        TestCase test2 = new TestCase(
                new int[] { 3, 2, 4 },
                6,
                new int[] { 1, 2 });

        TestCase test3 = new TestCase(
                new int[] { 3, 3 },
                6,
                new int[] { 0, 1 });

        TestCase[] testCases = new TestCase[] { test1, test2, test3 };

        Solution solution = new Solution();
        for (TestCase testCase : testCases) {
            int[] outPut = solution.twoSum(testCase.input, testCase.target);
            if (Arrays.equals(outPut, testCase.expectedOutPut)) {
                System.out.println("TestCase Pass");
            } else {
                System.out.println("TestCase Failed");
            }
        }

    }

}
