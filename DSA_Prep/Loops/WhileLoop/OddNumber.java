package DSA_Prep.Loops.WhileLoop;
//Print all odd numbers between 1 and 100.
public class OddNumber {
    public static void main(String[] args) {
        int num = 1;
        while(num <= 100){
            if(num%2==1){
                System.out.print(num+" ");
                
            }
            num++;
        }
    }
}
