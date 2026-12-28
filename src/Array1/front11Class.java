package Array1;

public class front11Class {
    public static void main(String[] args) {

    }

    // return an array made up of the first elements
    // of two different arrays. if eitehr array is of length 0
    // just return the first element of the array that has a length.
    public int[] front11(int[] a, int[] b) {
        if(a.length == 0 && b.length == 0) {
            return new int[0];
        }
        else if(a.length == 0) {
            return new int[]{b[0]};
        }
        else if(b.length == 0) {
            return new int[]{a[0]};
        }
        else {
            return new int[]{a[0], b[0]};
        }

    }
}
