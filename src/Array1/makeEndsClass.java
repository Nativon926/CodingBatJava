package Array1;

public class makeEndsClass {
    public static void main(String[] args) {
        int[] oneArr = new int[] {1};
        int[] testArr = new int[] {1,2,3};

        for(int n: makeEnds(oneArr)) {
            System.out.print(n + " ");
        }

        System.out.println();

        for(int n: makeEnds(testArr)) {
            System.out.print(n + " ");
        }
    }

    // Given an array of unknown length,
    // return a new array consisting of the first
    // and last element of the given array.
    // array will have at least one element
    public static int[] makeEnds(int[] nums) {
        // The array returned still needs to be of
        // 2 length, so the first and last element
        // will be the same!
        if(nums.length == 1) {
            return new int[] {nums[0], nums[0]};
        }
        else{
            return new int[] {nums[0], nums[nums.length-1]};
        }
    }
}
