package Array1;

public class maxEnd3Class {
    public static void main(String[] args) {
        int[] testArr = new int[] {1, 2, 3};
        int[] testArr2 = new int[] {5, 2, 3};

        // Test for largest last element.
        for(int n : maxEnd3(testArr)) {
            System.out.print(n);
        }

        System.out.println();

        // Test for largest starting element
        for(int n : maxEnd3(testArr2)) {
            System.out.print(n);
        }

    }

    // Recieve an int array of a fixed size of 3
    // compare first and last element of the array
    // and replace the entire array with that largest
    // element and return the new array
    public static int[] maxEnd3(int[] nums) {
        if(nums[0] > nums[nums.length - 1]) {
            return new int[]{nums[0], nums[0], nums[0]};
        }
        else {
            return new int[]{nums[nums.length - 1], nums[nums.length - 1], nums[nums.length - 1]};
        }
    }
}
