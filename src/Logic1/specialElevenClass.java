package Logic1;

public class specialElevenClass {
    public static boolean specialEleven(int n) {
        return n % 11 == 0 || (n - 1) % 11 == 0;
    }
}
