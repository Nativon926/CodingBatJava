package Array1;

public class double23Class {
    public static void main(String[] args) {
        int[] testT = new int[] {3,3,2};
        int[] testF = new int[] {1, 1};

        System.out.println(double23(testT));
        System.out.println(double23(testF));
    }

    // Given at array of at most 3 elements,
    // if it contains 2 at least two times or 3 two times
    // return true, otherwise false.
    public static boolean double23(int[] nums) {
        int count2 = 0;
        int count3 = 0;

        for(int i =0; i < nums.length; i++) {
            if(nums[i] == 2 ) {
                count2++;
            }
            if(nums[i] == 3) {
                count3++;
            }
        }

        if(count2 > 1 || count3 > 1) {
            return true;
        } else {
            return false;
        }
    }
}
