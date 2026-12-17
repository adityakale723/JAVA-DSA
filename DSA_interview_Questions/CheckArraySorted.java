package DSA_interview_Questions;

public class CheckArraySorted {

    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 3, 7};

        CheckArraySorted cs = new CheckArraySorted();
        cs.checkSorted(arr);
    }

    void checkSorted(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            if (arr[i] > arr[i + 1]) {
                System.out.println("Array is not sorted");
                return;
            }
        }

        System.out.println("Array is sorted");
    }
}