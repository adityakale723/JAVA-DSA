package DSA_Prep.String;

public class ReverseString {

    public static void main(String[] args) {

        char[] c = { 'H', 'e', 'l', 'l', 'o' };
        // loop + mew Array
        // char[] newArray = new char[c.length];
        // int i = c.length - 1;
        // int j = 0;
        // while (i >= 0) {
        // newArray[j] = c[i];
        // i--;
        // j++;
        // }
        // System.out.println(newArray);

        // // 2 pointers Approach
        int start = 0;
        int end = c.length - 1;

        while (start < end) {
            char temp = c[start];
            c[start] = c[end];
            c[end] = temp;
            start++;
            end--;
        }

        for (char ch : c) {
            System.out.print(ch);
        }

    }

}
