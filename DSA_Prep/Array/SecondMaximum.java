package DSA_Prep.Array;

public class SecondMaximum {
    public static void main(String[] args) {
        int[]arr = {10,10,6,4,2,8,6,5,65,32};
        int max = 0;
        int secMax = 0;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] >= max) {
                secMax = max;
                max = arr[i];
            }
            else if (arr[i] > secMax && arr[i] != max) {
                secMax = arr[i];
            }
        }
        System.out.println("Maximum: "+max);
        System.out.println("Second Maximum: "+secMax);
       
    }
}
