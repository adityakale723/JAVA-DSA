package DSA_Prep.HW;

public class CalcArray {
    public static void main(String[] args) {
        int[] arr = {2,4,5,8,4,3,8,20};

        for(int i = 0; i<arr.length;i++){
           
            if (arr[i]%2==0 ) {
              arr[i] = arr[i]*2;
            }else{
                 arr[i] = arr[i]+10;
            }
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
