package Logic2;

public class loneSumClass {
    public int loneSum(int a, int b, int c) {
        if(a == b && c == a) {
            return 0;
        }
        else if(a == b) {
            return c;
        } else if (b == c) {
            return a;
        } else if (a == c) {
            return b;
        }else {
            return a + b + c;
        }
    }
}
