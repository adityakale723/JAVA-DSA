package DSA_Prep.Array;
//Leetcode 121
public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
        int maximumProfit = 0;
       int bestBuy = arr[0];

        for (int i = 1; i < arr.length; i++) {
             
              int currentMaximumProfit=arr[i]-bestBuy;
            if (currentMaximumProfit>maximumProfit) {
               maximumProfit=currentMaximumProfit;
              
            }
            if (arr[i]<bestBuy) {
                bestBuy=arr[i];
            }
            if (maximumProfit<=0) {
                System.out.println("0");
            }

        }

              System.out.println("Maximum profit"+" = " +maximumProfit);
    }
}
