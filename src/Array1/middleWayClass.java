package Array1;

public class middleWayClass {
    public static void main(String[] args) {
        int[] testArr = new int[] {1, 2, 3};
        int[] testArr2 = new int[] {4, 5, 6};

        for(int n : middleWay(testArr, testArr2)) {
            System.out.print(n + " ");
        }

    }

    // take the middle element from two three lengthed arrays
    // the first array's middle element will be the first
    // element in the new array
    public static int[] middleWay(int[] a, int[] b) {
        return new int[] {a[1], b[1]};
    }
}
