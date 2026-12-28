package Array1;

public class midThreeClass {
    public static void main(String[] args) {
        int[] arr5 = new int[] {1, 2, 3, 4, 5};
        int[] arr7 = new int[] {1, 2, 4, 5, 3, 6, 7};

        for(int n : midThree(arr5)) {
            System.out.print(n);
        }
        System.out.println();
        for(int n : midThree(arr7)) {
            System.out.print(n);
        }
    }

    // Return the middle three elements of an odd array
    // array will be at least length 3.
    public static int[] midThree(int[] nums) {
        // if length three return array as is
        if(nums.length == 3) {
            return nums;
        } else {
            return new int[] {nums[(nums.length/ 2) - 1], nums[(nums.length/ 2)],
                    nums[(nums.length/ 2) + 1]};
        }
    }
}
