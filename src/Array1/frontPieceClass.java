package Array1;

public class frontPieceClass {
    public static void main(String [] args) {
        int[] testArr = new int[]{1,2,3,4};
        int[] testShortArr = new int[]{1};

        for(int n : frontPiece(testArr)) {
            System.out.print(n);
        }
        System.out.println();

        for(int n : frontPiece(testShortArr)) {
            System.out.print(n);
        }
    }

    // Return an array of the first two elements
    // of an unknown size given array. If the array is
    // less than two elements simply return the array as is.
    public static int[] frontPiece(int[] nums) {
        int[] arrTwo = new int[2];
        if(nums.length < 2) {
            return nums;
        } else {
            arrTwo[0] = nums[0];
            arrTwo[1] = nums[1];
        }

        return arrTwo;
    }
}
