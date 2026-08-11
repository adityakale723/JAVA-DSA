package DSA_Prep.Array;

import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

class NthMinMaxSolution {

    public int nthMax(int[] nums, int nth) {

        TreeSet<Integer> set = new TreeSet<>(Comparator.reverseOrder());

        for (int num : nums) {
            set.add(num);
        }

        if (nth <= 0 || nth > set.size()) {
            System.out.println("Nth is Invalid");
            return -1;
        }
        return set.toArray(new Integer[0])[nth - 1];
    }

    // for nthMin
    public int nthMin(int[] nums, int nth) {

        TreeSet<Integer> set = new TreeSet<>();

        for (int num : nums) {
            set.add(num);
        }

        if (nth <= 0 || nth > set.size()) {
            System.out.println("Nth is Invalid");
            return -1;
        }
        return set.toArray(new Integer[0])[nth - 1];
    }

    public int nthNumber(int[] nums, int nth,int choice) {
        
        if (nth <= 0 || nth > nums.length) {
            System.out.println("Nth is Invalid");
            return -1;
        }
        // TreeSet<Integer> set = new TreeSet<>();
        TreeSet<Integer> set =choice==2? new TreeSet<>(): new TreeSet<>(Comparator.reverseOrder());
        
            for (int num : nums) {
            set.add(num);
        }
        
        
        return set.toArray(new Integer[0])[nth - 1];
    }

}

class Test_case{
    int [] input;
     
    
    Test_case(int[]input , int nth ){
        this.input = input;
        
         
    }
}
public class NthMaximumAndMinimum {
    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       System.out.print("Enter Nth Number: ");

       int nth= sc.nextInt();
       
            System.out.println(
                    "Enter 1 for Nth Largest Number\n" +
                    "Enter 2 for Nth Smallest Number"
            );       
             int choice = sc.nextInt();

        Test_case test1 = new Test_case(new int[]{3,2,1},nth);
        Test_case test2 = new Test_case(new int[]{1,2},nth);
        Test_case test3 = new Test_case(new int[]{2,2,3,1},nth);

        Test_case [] testcases = new Test_case[]{test1,test2,test3};

        NthMinMaxSolution solution = new NthMinMaxSolution();
        
        for (Test_case testCase : testcases) {

          System.out.println(solution.nthNumber(testCase.input,nth, choice));  

            switch (choice) {
                case 1:
                    System.out.println(nth+" "+"Largest number is"+" "+solution.nthMax(testCase.input,testCase.nth));
                    break;
                case 2:
                    System.out.println(nth+" "+"Smallest number is"+" "+solution.nthMin(testCase.input,testCase.nth));
                    break;
                    default:
                    System.out.println("Invalid choice");
                    break;
            }
                
          
               
           
         
        }



sc.close();;
    }
}
