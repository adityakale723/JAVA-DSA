package DSA_interview_Questions;

public class SecondLargestNumber {


    public static void main(String[] args) {
        int[] arr = {9,37,76,42,99,57};
        SecondLargestNumber sl = new SecondLargestNumber();
        sl.findSecondLargest(arr);
    }

   void findSecondLargest(int[] arr) {
    int largest = Integer.MIN_VALUE;
    int secLagrest = Integer.MIN_VALUE;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] > largest) {
            secLagrest = largest;
            largest = arr[i];
        }else if (arr[i] < largest && arr[i] > secLagrest) {
            secLagrest = arr[i];
        }
    }
    System.out.println(secLagrest);

}
}
