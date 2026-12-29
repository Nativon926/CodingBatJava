package Logic1;

public class shareDigitClass {
    public boolean shareDigit(int a, int b) {
        if(a / 10 == b / 10) return true;
        if(a / 10 == b % 10) return true;
        if(a % 10 == b / 10) return true;
        if(a % 10 == b % 10) return true;
        else return false;
    }
}
