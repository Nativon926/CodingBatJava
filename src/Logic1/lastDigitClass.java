package Logic1;

public class lastDigitClass {
    public static void main(String[] args) {
        System.out.println(lastDigit(23, 10, 13));
    }

    public static boolean lastDigit(int a, int b, int c) {
        if ((a % 10) == (b % 10)) return true;
        if ((a % 10) == (c % 10)) return true;
        if ((b % 10) == (c % 10)) return true;
        return false;

    }
}
