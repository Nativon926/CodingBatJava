package Array1;

public class plusTwoClass {
    public static void main(String[] args) {
        int[] arr1 = new int[] {1, 2};
        int [] arr2 = new int[] {3, 4};

        for(int n : plusTwo(arr1, arr2)) {
            System.out.print(n);
        }
    }

    // Combine two arrays of length two into a new
    // array of length four and return that array.
    public static int[] plusTwo(int[] a, int[] b) {
        return new int[] {a[0], a[1], b[0], b[1]};
    }
}
