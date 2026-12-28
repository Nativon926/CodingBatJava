package Array1;

public class makeLast {
    public static void main(String[] args) {
        int[] testArr = new int[]{1, 2, 3};

        for(int n : makeLastMethod(testArr)) {
            System.out.print(n);
        }
    }

    //Given an array of unknown size, return a new array
    // where the size of the array is doubles and the
    // elements of the array of been switched to 0
    // except for the last element remains untouched
    public static int[] makeLastMethod(int[] nums) {
        // Creates an array of double size filled with
        // all zeros.
        int[] doubleNums = new int[nums.length * 2];
        doubleNums[doubleNums.length - 1] = nums[nums.length - 1];

        return doubleNums;
    }
}
