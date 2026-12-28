package Array1;

public class swapEndsClass {
    public static void main(String[] args) {
        int[] testArr = new int[] {1, 2, 3, 4};

        for(int n : swapEnds(testArr)) {
            System.out.print(n);
        }
    }

    // Given an array of unknown length of at least 1,
    // switch the first element with the last element
    // then return the changed array.
    public static int[] swapEnds(int[] nums) {
        int temp = nums[nums.length - 1];

        if(nums.length == 1) {
            return nums;
        } else {
            nums[nums.length - 1] = nums[0];
            nums[0] = temp;
        }

        return nums;
    }
}
