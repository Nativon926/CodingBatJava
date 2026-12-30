package String2;

public class mixStringClass {
    public String mixString(String a, String b) {
        // if a is null just return b
        if(a.length() < 1) {
            return b;
        }
        //if b is null just return a
        if(b.length() < 1) {
            return a;
        }

        // At this point their first two characters should be ok to add.
        String result = "" + a.charAt(0) + b.charAt(0);

            if(a.length() >= b.length()) {
                for(int i = 1; i < a.length(); i++) {
                    if(i < b.length()) {
                        result += "" + a.charAt(i) + b.charAt(i);
                    } else {
                        result += "" + a.charAt(i);
                    }
                }
            } else {
                for(int i = 1; i < b.length(); i++) {
                    if( i < a.length()) {
                        result += "" + a.charAt(i) + b.charAt(i);
                    } else {
                        result += "" + b.charAt(i);
                    }
                }
            }
        return result;
    }
}
