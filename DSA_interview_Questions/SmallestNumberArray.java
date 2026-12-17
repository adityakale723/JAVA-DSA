package DSA_interview_Questions;

public class SmallestNumberArray {
    public static void main(String[] args) {
        int[] arr = {9,37,76,42,99,57};
        SmallestNumberArray lm = new SmallestNumberArray();
        lm.findSmallest(arr);
    }
    
    //[9,37,76,42,99,57]
    void findSmallest(int [] arr){
        int smallestNum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i]<smallestNum) {
                smallestNum = arr[i];
            }
        }
        System.out.println("Smallest number in the given Array is: " + smallestNum);
    }
}
