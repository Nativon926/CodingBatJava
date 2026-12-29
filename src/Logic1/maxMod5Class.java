package Logic1;

public class maxMod5Class {
    public int maxMod5(int a, int b) {
        // If values the same no matter what return 0
        if(a == b) {
            return 0;
        }
        // else if the values have the same remainder
        // when divided by 5, return the smaller value
        else if((a % 5) == (b % 5)) {
            if( a < b) return a;
            else return b;
        } else {
            if(a > b) return a;
            else return b;
        }
    }
}
