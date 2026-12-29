package Logic1;

public class in1To10Class {
    public static void main(String[] args) {
        System.out.println((in1to10(9, true)));
    }
    public static boolean in1to10(int n, boolean outsideMode) {
        if(outsideMode && (n <= 1 || n >= 10 )) {
            return true;
        }
        if(!outsideMode && n >= 1 && n <=10) {
            return true;
        }
        return false;
    }
}
