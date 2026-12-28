package Array1;

public class maxTripleClass {
    public static void main(String[] args) {
        int[] testArr = new int[] {1, 2, 3};


        System.out.println(maxTriple(testArr));
    }

    // Given an array of odd length, compare the first, middle and last
    // values and return the largest
    public static int maxTriple(int[] nums) {
        int largest = nums[0];

        if(largest < nums[nums.length / 2]) {
            largest = nums[nums.length / 2];
        }

        if(largest < nums[nums.length - 1]) {
            largest = nums[nums.length - 1];
        }

        return largest;
    }
}
