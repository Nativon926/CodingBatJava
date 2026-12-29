package Logic1;

public class love6Class {

    // Returns true if either of the numbers are 5
    // or if their sum of different equals 6
    // otherwises, false.
    public boolean love6(int a, int b) {
        if(a == 6 || b == 6 || a - b == 6 || a + b == 6 || b - a == 6) {
            return true;
        } else  {
            return false;
        }
    }
}
