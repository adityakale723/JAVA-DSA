package DSA_interview_Questions;
import java.util.HashSet;
import java.util.Set;
public class FindDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 5, 1};
        FindDuplicates fd = new FindDuplicates();
        fd.findDuplicates(arr);
    }

    void findDuplicates(int[]arr){
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicate = new HashSet<>();

        for (int num : arr) {
           boolean added =  seen.add(num);
            if(!added){
                duplicate.add(num);
            }
        }
        System.out.println("Duplicate elements: " + duplicate);
    }
}
