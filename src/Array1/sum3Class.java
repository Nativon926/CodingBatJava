package Array1;

public class sum3Class {
    public static void main(String[] args) {
        int[] threeArr = new int[] {1, 2, 3};
        System.out.println("The sum of the 3 numbered array is: " + sum3(threeArr));
    }

    // return the sum of all the elements within an array on length 3
    public static int sum3(int[] nums) {
        return nums[0] + nums[1] + nums[2];
    }
}
