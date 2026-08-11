package DSA_Prep.Loops.WhileLoop;

import DSA_Prep.MyUtils.Number;

// Print all even numbers between 1 and 100.
public class EvenNumber {
    public static void main(String[] args) {

        Number n = new Number();

        int num = 1;
        while (num <= 100) {
            if (n.isEvenNumber(num)) {
                System.out.println(num);
            }
            num++;
        }
    }

}
