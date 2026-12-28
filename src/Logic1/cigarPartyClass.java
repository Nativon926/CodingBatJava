package Logic1;

public class cigarPartyClass {
    public static void main(String[] args) {
        System.out.println(cigarParty(30, false));
        System.out.println(cigarParty(50, false));
        System.out.println(cigarParty(70, true));
    }

    public static boolean cigarParty(int cigars, boolean isWeekend) {
        if(isWeekend) {
            if(cigars >= 40) {
                return true;
            } else {
                return false;
            }
        }

        if(cigars >= 40 && cigars <= 60) {
            return true;
        }
        return false;
    }
}
