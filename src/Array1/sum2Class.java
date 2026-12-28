package Array1;

public class sum2Class {
    public static void main(String[] args) {
        int[] testArr = new int[]{1,2,3};
        int[] singleArr = new int[]{1};
        int[] nullArr = new int[0];

        System.out.println("Three element test: " + sum2(testArr));
        System.out.println("One element test: " + sum2(singleArr));
        System.out.println("Zero element test: " + sum2(nullArr));

    }

    // The array length is unknown,
    // This method returns the sum of the first two elements of the array
    // if the length is less that 2, return the value of the element
    // if the length is 0, return 0
    public static int sum2(int[] nums) {
        if(nums.length == 0) {
            return nums.length;
        }
        else if(nums.length == 1) {
            return nums[0];
        }
        else {
            return nums[0] + nums[1];
        }
    }
}
