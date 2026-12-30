package String2;

public class xyzThereClass {
    public static void main(String[] args) {
        xyzTwo(".xyz");
    }
    public static boolean xyzTwo(String str) {
        if(str.substring(0, 4).equals(".xyz")) {
            return false;
        } return true;
    }
    public boolean xyzThere(String str) {
        // if it starts with the .xyz it will not count
        if(str.startsWith(".xyz")) {
            str = str.substring(5);
        }
        for(int i = 0; i < str.length() - 4; i++) {
            if(str.substring(i, i + 4).equals(".xyz")) {
                str = str.substring(5);
            } else if (str.substring(i, i + 3).equals("xyz")) {
                return true;
            }
        }
        return false;
    }
}
