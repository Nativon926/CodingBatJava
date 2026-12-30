package String2;

public class endOtherClass {
    public static boolean endOther(String a, String b) {
        // switches both strings to just lower case for easier computations
        a = a.toLowerCase();
        b= b.toLowerCase();

        if(a.endsWith(b) || b.endsWith(a)) {
            return true;
        } else {
            return false;
        }
    }
}
