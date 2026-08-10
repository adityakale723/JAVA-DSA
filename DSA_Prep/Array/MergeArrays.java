package DSA_Prep.Array;

import java.util.ArrayList;

//merge  two sorted array 
public class MergeArrays {

    public static void main(String[] args) {
 
    int arr1[] = {1,2,3,4,5,10};
    int arr2[] = {5,7,9,11,14};
    ArrayList<Integer> finalArray = new ArrayList<>();
    
    int i =0;
    int j =0;

    while (i<arr1.length && j<arr2.length) {

        if (arr1[i]<=arr2[j]) {
            finalArray.add(arr1[i]);
            i++;
        }else{
            finalArray.add(arr2[j]);
            j++;
        }

    }
        while (i <arr1.length) {
            finalArray.add(arr1[i]);
            i++;
        }

        while (j <arr2.length) {
            finalArray.add(arr2[j]);
            j++;
        }

    System.out.println(finalArray);

 }
}
