package Array1;

public class make2Class {
    public static void main(String[] args) {
        int[] a = new int[] {4, 5};
        int[] a1 = new int[] {4};
        int[] a2 = new int[] {};
        int[] b = new int[] {1, 2, 3};

        printArray(make2(a, b));
        printArray(make2(a1, b));
        printArray(make2(a2, b));


    }

    // method that prints any arrays sent to it
    // for ease of testing.
    public static void printArray(int[] array) {
        for(int n : array) {
            System.out.print(n);
        }
        System.out.println();
    }

    // create a new array using the elements from a
    // followed by elements in array b, the new array
    // will only be length 2.
    public static int[] make2(int[] a, int[] b) {
        // if a is empty, use the first elements in b
        if(a.length == 0) {
            return new int[] {b[0], b[1]};
        }

        // if a has one element
        if(a.length == 1) {
            return new int[]{a[0], b[0]};
        }

        // if a already has two elements
        return new int[]{a[0], a[1]};
    }
}
