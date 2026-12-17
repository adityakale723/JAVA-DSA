package DSA_interview_Questions;

public class SumOfArray {

    public static void main(String[] args) {
        
    
    int[] arr = {10, 20, 30, 40, 50};
    SumOfArray sa = new SumOfArray();
    sa.calculateSum(arr);

    }

    void calculateSum(int[] arr){
        int sum = 0;
        for (int i : arr) {
            sum = sum + i;
        }
        System.out.println("Sum of array elements: " + sum);
    }
}
