package Array1;

public class makeMiddleClass {
    public static void main(String[] args) {
        int[] arr4 = new int[]{1, 2, 3, 4};
        int[] arr6 = new int[]{1,2,3,4,5,6};

        for(int n : makeMiddle(arr4)) {
            System.out.print(n);
        }
        System.out.println();
        for(int n : makeMiddle(arr6)) {
            System.out.print(n);
        }
    }

    // Array given has even length of at least 2,
    // return a new array containing the middle
    // two elements from the given array.
    public static int[] makeMiddle(int[] nums) {
        return new int[]{nums[(nums.length / 2) - 1], nums[(nums.length / 2)]};
    }
}
