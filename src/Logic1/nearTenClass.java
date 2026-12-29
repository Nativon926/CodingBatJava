package Logic1;

public class nearTenClass {
    public boolean nearTen(int num) {
        return ((2 + num) % 10 == 0) || (( 2 - num) % 10 == 0) || ((num - 2) % 10 == 0) ||
                ((1 + num) % 10 == 0) || ((1 - num) % 10 == 0) || ((num - 1) % 10 == 0) ||
                (num % 10) == 0;
    }
}
