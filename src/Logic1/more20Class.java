package Logic1;

public class more20Class {
    public static void main(String[] args) {
        System.out.println(more20(21));
        System.out.println("21 - 1 = " + (21 - 1));
        System.out.println("20 % 20 = " + (20 % 20));
    }
    public static boolean more20(int n) {
        return ((n - 1) % 20 == 0)|| ((n - 2) % 20 == 0);
    }
}
