package String2;

public class xyBalanceClass {
    public static boolean xyBalance(String str) {
        boolean x = false;
        boolean y = false;
        for(int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == 'x') {
                x = true;
            }
            if(x && (str.charAt(i) == 'y')) {
                y = true;
            }
            if(x && y && str.charAt(i) == 'x') {
                y = false;
            }
        }

        if(!x) {
            return true;
        }
        return y;
    }
}
