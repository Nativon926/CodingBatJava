package String2;

public class doubleCharClass {
    public static void main(String[] args) {
        System.out.println(doubleChar("The"));
    }
    public static String doubleChar(String str) {
        String doub = "";
        for(int i = 0; i < str.length(); i++) {
            // add the characters at i twice to the new
            // string
            doub += str.substring(i, i + 1);
            doub += str.substring(i, i + 1);
        }

        return doub.toString();
    }
}
