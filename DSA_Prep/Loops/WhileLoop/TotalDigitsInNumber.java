package DSA_Prep.Loops.WhileLoop;
//Count and print the total number of digits in a given number.
public class TotalDigitsInNumber {
    public static void main(String[] args) {
        int n = 8379587;
        int totalDigits = 0;

        while (n>0) {

            int temp = n%10;//here we remove the last digit of a number
            totalDigits++;
            n=n/10;
           
        }
        System.out.println(totalDigits);
    }
}
