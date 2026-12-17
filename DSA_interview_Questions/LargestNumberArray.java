package DSA_interview_Questions;

public class LargestNumberArray {


    public static void main(String[] args) {
        int[] arr = {9,37,76,42,99,57};
        LargestNumberArray lm = new LargestNumberArray();
        lm.findLargest(arr);
    }
    
    //[9,37,76,42,99,57]
    void findLargest(int [] arr){
        int largestNum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i]>largestNum) {
                largestNum = arr[i];
            }
        }
        System.out.println("Largest number in the given Array is: " + largestNum);
    }
}
