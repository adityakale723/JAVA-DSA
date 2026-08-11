package DSA_Prep.Array;

public class ThirdMaximum {
    public static void main(String[]args){
        int arr[] = {2,7,3,1,9,4,5};
        int max = 0;
        int secMax =0;
        int thirdMax =0;
        int n = arr.length;

        for(int i = 0;i<n;i++){
            
            if (arr[i]>max) {
                thirdMax=secMax;
                secMax=max;
                max=arr[i];
            }
            else if (arr[i]>secMax) {
                thirdMax=secMax;
                secMax=arr[i];
                
            }
            else if(arr[i]>thirdMax && secMax<thirdMax){
                
               thirdMax=arr[i];
               

            }
        }

        if (thirdMax==0) {
            System.out.println("Maximum: "+max);
        }else{
        System.out.println("Maximum: "+max);
        System.out.println("Second Maximum: "+secMax);
        System.out.println("Third Maximum: "+thirdMax);
        }
    }
}
