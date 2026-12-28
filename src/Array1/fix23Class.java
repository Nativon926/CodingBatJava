package Array1;

public class fix23Class {
    public static void main(String[] args) {
        int[] testT = new int[] {1, 2, 3};
        int[] testF = new int[] {1, 2, 2};

        for(int n : fix23(testT)) {
            System.out.print(n);
        }
        System.out.println();
        for(int n : fix23(testF)) {
            System.out.print(n);
        }
    }

    // Array will be of fixed size 3
    // if there is a 2 within the array
    // followed by a 3 immediately,
    // set that 3 to 0 and return the
    // new array
    public static int[] fix23(int[] nums) {
        for(int i = 0; i < nums.length - 1; i++) {
            if(nums[i] == 2 && nums[i + 1] == 3) {
                nums[i + 1] = 0;
            }
        }

        return nums;
    }
}
