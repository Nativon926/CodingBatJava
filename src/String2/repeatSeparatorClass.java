package String2;

public class repeatSeparatorClass {
    public static String repeatSeparator(String word, String sep, int count) {
        String result = "";
        // Loop as many times as needed to meet count
        for(int i = 0; i < count; i++) {
            // add the word to the string as many times as count
            result += word;
            // only add the separator if it's not the last count;.
            if(i == count - 1) {
                break;
            } else {
                result += sep;
            }
        }
        return result;
    }
}
