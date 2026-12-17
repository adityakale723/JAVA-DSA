package DSA_interview_Questions;

public class ReverseArray {
    public static void main(String[] args) {
        int [] arr = {2,4,2,7,9,9,1};
        ReverseArray ra = new ReverseArray();
        ra.reverseArray(arr);
        

    }
    void reverseArray(int[]arr){
        int start = 0;
        int end = arr.length-1;
        
        while (start < end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        start++;
        end--;
    }
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
