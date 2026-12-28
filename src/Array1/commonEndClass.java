package Array1;

public class commonEndClass {
    public static void main(String[] args) {
        int[] first = new int[] {1, 2, 3};
        int[] sec = new int[] {7, 3};
        int[] third = new int[] {3, 4};
        int[] fourth = new int[] {1, 4};

        System.out.println("Same end is: " + commonEnd(first, sec));
        System.out.println("No similarities at ends is: " + commonEnd(first, third));
        System.out.println("Same start is: " + commonEnd(first, fourth));
    }

    // Returns true if the first elements are the same
    // OR the last elements are the same.
    // ELSE return false
    public static boolean commonEnd(int[] a, int[] b) {
        if(a[0] == b[0]) {
            return true;
        }
        else if(a[a.length - 1] == b[b.length - 1]) {
            return true;
        }

        return false;
    }
}
