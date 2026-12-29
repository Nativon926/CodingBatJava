package Logic2;

public class evenlySpacedClass {

    public boolean evenlySpace (int a, int b, int c) {
        int temp = 0; // for swapping purposes.
        // compare a and b, if a is greater swap them.
        if( a > b) {
            temp = a;
            a = b;
            b = temp;
        }
        // compare b and c, if c is greater swap.
        if( b > c) {
            temp = b;
            b = c;
            c = temp;
        }
        // compare a and b once more, if a is greater swap.
        if( a > b) {
            temp = a;
            a = b;
            b = temp;
        }

        return (Math.abs(a - b) == Math.abs(b - c));

        }

    }