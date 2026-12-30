package String2;

public class xyzThereClass {
    public static void main(String[] args) {
        System.out.println(xyzTwo("abc.xyzxyz"));
    }
    public static boolean xyzTwo(String str) {
        for(int i = 0; i < str.length() - 2; i++) {
            if(str.substring(i, i + 3).equals("xyz")) {
                if(i == 0 || str.charAt(i - 1) != '.') {
                    return true;
                }
            }
        }
        return false;
    }
}
