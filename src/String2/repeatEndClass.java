package String2;

public class repeatEndClass {
    public static void main(String[] args) {
        System.out.println(repeatEnd("Hello", 3));
    }
    public static String repeatEnd(String str, int n) {
        String result = "";

        str= str.substring(str.length() - n);

        for(int i = 0; i < n; i++) {
            result += str;
        }
        return result;
    }
}
