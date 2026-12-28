package Array1;

public class start1Class {
    public static void main(String[] args) {
        int[] arr1 = new int[]{1, 2, 3};
        int[] arr2 = new int[]{1, 4};
        int[] arrF = new int[]{4, 1};

        System.out.println(start1(arr1, arr2));
        System.out.println(start1(arr1, arrF));
    }

    // Check the first element of each array
    // and return the count of each array that has
    // a 1 at the start. some arrays may be of length
    // 0.
    public static int start1(int[] a, int[] b) {
        int count1 = 0;

        if(a.length >= 1 && a[0] == 1) {
            count1++;
        }
        if(b.length >= 1 && b[0] == 1) {
            count1++;
        }

        return count1;
    }
}
