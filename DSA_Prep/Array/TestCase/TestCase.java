package DSA_Prep.Array.TestCase;

public class TestCase {

    public int[] input;
    public int target;
    public int[] expectedOutput;

    public int expectedCount;
    public int[] expectedArray;

    // Two Sum
    public TestCase(int[] input, int target, int[] expectedOutput) {
        this.input = input;
        this.target = target;
        this.expectedOutput = expectedOutput;
    }

    // Remove Duplicates
    public TestCase(int[] input, int expectedCount, int[] expectedArray, boolean removeDuplicates) {
        this.input = input;
        this.expectedCount = expectedCount;
        this.expectedArray = expectedArray;
    }
}