package DSA_Prep.Array;
import java.util.Arrays;
import java.util.HashMap;
//Leetcode 1
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }
}

public class TwoSumTest {
    public static void main(String[] args) {
       Solution soln = new Solution();
      
        Entity test1=new Entity(new int[]{2,7,11,15}, new int[]{0,1}, 9);
        Entity test2=new Entity(new int[]{3,2,4}, new int[]{1,2}, 6);
        Entity test3=new Entity(new int[]{3,3}, new int[]{0,1}, 6);
        
            Entity[] testCases = new Entity[]{test1,test2,test3};
            for (Entity test : testCases) {
               int[] result =  soln.twoSum(test.input, test.target);
                 if (Arrays.equals(result, test.expectedResult)) {
                     System.out.println("TestCase Pass");
                 }else{
                     System.out.println("TestCase Fail");
                 }
            }

       

    }
}

class Entity{
    int[] input;
    int[] expectedResult;
    int target;
    Entity(int[] input,int[] expectedResult,int target){
        this.input=input;
        this.expectedResult=expectedResult;
        this.target=target;
    }
}
