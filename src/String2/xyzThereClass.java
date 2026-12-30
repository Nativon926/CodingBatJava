package String2;

public class xyzThereClass {
    public static void main(String[] args) {
        System.out.println(xyzTwo(".xyz"));
        System.out.println(xyzTwo("xyz"));
        System.out.println(xyzTwo("abcxyz"));
        System.out.println(xyzTwo("abcxy"));
    }
    public static boolean xyzTwo(String str) {
        // if the string starts with the string return false
        if(str.length() > 3 && str.substring(0, 4).equals(".xyz")) {
            return false;
        }
        // is the string starts with the string, return true,
        // cannot have a '.' before the start.
        if(str.startsWith("xyz")) {
            return true;
        }

        // iterate through the string until there's at least two more
        // indexes left to check for the sequence/string.
        for(int i = 1; i < str.length() - 2; i++) {
            if(str.substring(i, i + 3).equals("xyz")) {
                // if a '.' proceeds the string, return false.
                if(str.charAt(i - 1) == '.') {
                    return false;
                } else {
                    // if there is no '.' before the string return true;
                    return true;
                }
            }
        }
        // if xyz is not found, return false
        return false;
    }
    public boolean xyzThere(String str) {
        // if it starts with the .xyz it will not count
        if(str.startsWith(".xyz")) {
            str = str.substring(5);
        }
        for(int i = 0; i < str.length() ; i++) {
            if(str.substring(i, i + 4).equals(".xyz")) {
                str = str.substring(5);
            } else if (str.substring(i, i + 3).equals("xyz")) {
                return true;
            }
        }
        return false;
    }
}
