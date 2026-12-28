package Array1;

public class sameFirstLastClass {
    public static void main(String[] args) {
        int [] testArr = new int [] {1, 2, 3};
        System.out.println(sameFirstLast(testArr));
    }

    // Return true is the array length is greater than 1
    // And the first and last element are equal
    public static boolean sameFirstLast(int[] nums) {
        if(nums.length < 1) {
            return false;
        }
        else if(nums[0] == nums[nums.length - 1]){
            return true;
        }

        return false;
    }
}
