package Array1;

public class has23Class {
    public static void main(String[] args) {
        int[] trueArr = new int[] {3, 4};
        int[] falseArr = new int[] {4, 8};

        System.out.println(has23(trueArr));
        System.out.println(has23(falseArr));
    }

    // Returns true if the array of fixed length 2
    // contains a 2 or a 3
    public static boolean has23(int[] nums) {
        // Can simply return the expression as it will be true if true
        // and return false if false, do not need to waste time on a branch
        return nums[0] == 3 || nums[0] == 2 || nums[1] == 3 || nums[1] == 2;
    }
}
