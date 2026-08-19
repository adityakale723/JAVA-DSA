package DSA_Prep.Loops.WhileLoop;
import DSA_Prep.MyUtils.Number;
//Reverse the given number and print the reversed value.
public class ReverseDigitsInNumber {
    public static void main(String[] args) {

        Number myNumber=new Number();
        int result = myNumber.reverse(654);
        // int num = 654;

        // while (num>0) {
        //     System.out.print(num%10);
        //     num = num/10;
        // }
        System.out.println(result);

    }
}
