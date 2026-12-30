package String2;

public class prefixAgainClass {
    public static void main(String[] args) {
        System.out.println(prefixAgain("xx", 1));

    }
    public static boolean prefixAgain(String str, int n) {


        String prefix= str.substring(0, n);
        System.out.println(prefix);


        for(int i = n; i <= str.length() - n; i++) {
            System.out.println(str.substring(i, i + n) + " compared to " + prefix);
            if(str.substring(i, i + n).equals(prefix)) {
                return true;
            }
        }
        return false;
    }
}
