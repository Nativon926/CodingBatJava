package Logic1;

public class squirrelPlayClass {
    public static void main(String[] args) {

    }

    // Given a temp return true if it is between 60 and 90 inclusive
    // or if it is Summer between 60 and 100 inclusive
    public static boolean squirrelPlay(int temp, boolean isSummer) {
        if(isSummer) {
            return (temp >= 60 && temp <= 100);
        } else {
            return (temp >= 60 && temp <= 90);
        }
    }
}
