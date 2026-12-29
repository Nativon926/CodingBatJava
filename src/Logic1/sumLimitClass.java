package Logic1;

public class sumLimitClass {
    public int sumLimit(int a, int b) {
        if(String.valueOf(a).length() == String.valueOf(a + b).length()) {
            return (a + b);
        } else if(String.valueOf(a).length() > String.valueOf(a + b).length()) {
            return a;
        } else {
            return a; // ?
        }
    }
}
