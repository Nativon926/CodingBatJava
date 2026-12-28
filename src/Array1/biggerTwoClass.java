package Array1;

public class biggerTwoClass {
    public static void main(String[] args) {
        int[] firstArr = new int[]{1, 2};
        int [] secArr = new int[] {3, 4};
        int[] thirdArr = new int[] {0, 1};

        for(int n : biggerTwo(firstArr, secArr)) {
            System.out.print(n + " ");
        }
        System.out.println();
        for(int n : biggerTwo(firstArr, thirdArr)) {
            System.out.print(n + " ");
        }
    }

    // given two int arrays of length 2, return
    // the array with the bigger sum of values in each
    // array. If there's a tie, just return the first array.
    public static int[] biggerTwo (int[] a, int[] b) {
        if(a[0] + a[1] >= b[0] + b[1]) {
            return a;
        } else {
            return b;
        }
    }
}
