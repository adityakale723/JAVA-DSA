package DSA_Prep.Loops.WhileLoop;
//Print numbers from 10 down to 1 in reverse order.
public class ReverseNumber {
   static int num = 10;
    public static void main(String[] args) {
        while (num>=1) {
            System.out.print(num+" ");
            num--;
        }
    }
}
