package DSA_Prep.MyUtils;

public class Number {
    public boolean isEvenNumber(int num) {
        if (num % 2 == 0) {
            return true;
        }
        return false;
    }

    public boolean isOddNumber(int num) {
        if (num % 2 == 1) {
            return true;
        }
        return false;
    }

    public int factorial(int n) {

        int num = 1;

        int result = 1;

        while (num <= n) {
            result = num * result;
            num++;
        }
        return result;
    }

    public int reverse(int num){

        
        return num;
    }


}
