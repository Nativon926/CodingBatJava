package Array1;

public class unlucky1Class {
    public static void main(String[] args) {
        int[] unluckyArr = new int[] {1, 3, 2};
        int[] luckyArr = new int[] {1, 2, 3};
        int[] shortArr = new int[] {1, 1, 1, 3, 1};

        System.out.println(unlucky1(shortArr));
    }

    // a 1 followed by a 3 is considered unlucky
    // return true if there's a 1 followed by 3
    // in the first 2 or last 2 positions in the array
    public static boolean unlucky1(int[] nums) {
        boolean unlucky = false;

        // if array has less than two elements
        // cannot possibly have unlucky numbers
        // return false
        if(nums.length < 1 ) {
            return false;
        }

        // loop until there's 1 element left due to
        // checking first and next number in array
        // within the loop
        for(int i = 0; i < nums.length - 1; i++) {
            if(nums[i] == 1 && nums[i + 1] == 3){
                unlucky = true;
            }
        }

        // if the 1 is the middle of the array instead of first 2 or last 2 position
        // it is not unlucky.
        if(nums.length % 2 != 0 && nums.length > 3) {
            if(nums[nums.length / 2] == 1 && nums[(nums.length / 2) + 1] == 3) {
                return false;
            }
        }

        return unlucky;
    }
}
