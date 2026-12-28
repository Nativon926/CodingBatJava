package Array1;

public class rotateLeft3Class {
    public static void main(String[] args) {
        int[] testArr = new int[] {1, 2, 3};

        // foreach loop in Java
        // prints each element within the array.
        // array is altered by rotateLeft3
        for(int n : rotateLeft3(testArr)) {
            System.out.print(n);
        }

    }

    // Given a set array of length 3,
    // return a new array with each element shifted left
    // the first element will become the last element
    public static int[] rotateLeft3(int[] nums) {
        return new int[] {nums[nums.length - 2], nums[nums.length - 1], nums[0]};
    }
}
