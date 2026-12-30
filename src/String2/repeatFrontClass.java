package String2;

public class repeatFrontClass {
    public static void main(String[] args) {
        System.out.println(repeatFront("Chocolate", 4));
    }
    public static String repeatFront(String str, int n) {
        String result = "";
        int max = n;
        for(int i=0; i < max; i ++) {
            result += str.substring(0, n);
            n--;
        }
        return result;
    }
}
