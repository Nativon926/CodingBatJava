package Logic1;

public class dateFashionClass {
    public static void main(String[] args) {
        System.out.println(dateFashion(5, 10));
        System.out.println(dateFashion(5, 2));
        System.out.println(dateFashion(1, 10)); // auto no for 2 even if one is stylish
        System.out.println(dateFashion(5, 4));
    }

    // you & date is the rating of clothes worn
    // to receive a reservation at a restaurant for
    // self and your date. Range is 0 - 10.
    // return an int, 0 for no, 1 for maybe, and 2 for yes
    // yes if anyone has a style over 7
    // no if anyone has a style under 2
    // all else, maybe.
    public static int dateFashion(int you, int date) {
       if(you < 3 || date < 3) {
            return 0;
        }
        else if(you > 7 || date > 7) {
            return 2;
        }
        return 1;
    }
}
