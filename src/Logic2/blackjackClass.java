package Logic2;

public class blackjackClass {
    public static int blackjack(int a, int b) {
        if(a > 21 && b > 21) {
            return 0;
        } else if (a > b && a <= 21) {
            return a;
        } else if (b > 21){
            return a;
        } else {
            return b;
        }
    }
}
