package DSA_interview_Questions;

public class CountEvenOdd {
    public static void main(String[] args) {
        int[] arr =  {2, 5, 8, 3, 10, 7};
        CountEvenOdd eo = new CountEvenOdd();
        eo.countEvenOdd(arr);

    }

    void countEvenOdd(int[] arr){
        int even = 0;
        int odd = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                even = even + 1;

            }else{
                odd = odd + 1;
            }
        }
        System.err.println("Even numbers: " + even);
        System.err.println("Odd numbers: "+ odd);
    }
}
