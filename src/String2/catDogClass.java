package String2;

public class catDogClass {
    public static void main (String[] args) {
        catDog("catdog");
    }
    public static boolean catDog(String str) {
        int catCount = 0;
        int dogCount = 0;

        for(int i = 0; i < str.length() - 2; i++) {
            System.out.println(str.substring(i, i+3));
            if (str.substring(i, i + 3).equals("cat")) {
                catCount++;
            }
            else if (str.substring(i, i + 3).equals("dog")) {
                dogCount++;
            }
        }

        return (catCount == dogCount);
    }
}
