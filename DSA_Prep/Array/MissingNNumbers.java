package DSA_Prep.Array;

public class MissingNNumbers {
    public static void main(String[] args) {
        int nums[] = { 13, 10, 16 };
        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
        for (int i = min; i <= max; i++) {
            boolean fond = false;

            for (int num : nums) {
                if (num == i) {
                    fond = true;
                    break;
                }
            }
            if (!fond) {
                System.out.println("Missing: " + i);
            }
        }

    }
}
