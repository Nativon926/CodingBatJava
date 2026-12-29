package Logic1;

public class greenTicketClass {
    public int greenTicket(int a, int b, int c) {
        if (a == b && b == c) {
            return 20;
        } else if (a == b || b == c || c == a) {
            return 10;
        } return 0;
    }
}
