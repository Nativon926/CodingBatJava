package Logic2;

public class closeFarClass {
    public static void main(String[] args) {
        System.out.println(closeFar(1, 2, 3));
    }
    public static boolean closeFar(int a, int b, int c) {
        if((Math.abs(a - b) <= 1) && Math.abs(a - c) != 1 && Math.abs(b - c) != 1) {
            return true;
        } else if((Math.abs(a - c) <= 1) && (Math.abs(a - b) != 1) && Math.abs(b - c) != 1) {
            return true;
        }
        return false;
    }
}
