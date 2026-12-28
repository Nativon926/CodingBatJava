package Array1;

public class reverse3Class {
    public static void main(String[] args) {
        int[] testArr = new int[] {1, 2, 3};

        for(int n: reverse3(testArr)) {
            System.out.print(n);
        }
    }

    // Take an int array with a fixed size of three
    // and return that array with its elements
    // in reverse order
    public static int[] reverse3(int[] nums) {
        return new int[] {nums[nums.length-1], nums[1], nums[0]};
    }
}
