package Logic1;

public class lessBy10Class {
    public static void main(String [] args) {
        System.out.println(lessBy10(1, 7, 11));
    }
    public static boolean lessBy10(int a, int b, int c) {
        if(a + 10 <= b) return true;
        if(a + 10 <= c) return true;
        if(b + 10 <= a) return true;
        if(b + 10 <= c) return true;
        if(c + 10 <= a) return true;
        if(c + 10 <= b) return true;
        return false;
    }
}
