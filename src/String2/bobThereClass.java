package String2;

public class bobThereClass {
    public boolean bobThere(String str) {
        for(int i = 0; i < str.length(); i++) {
            if(str.substring(i).length() > 2 && (str.charAt(i) == 'b' && str.charAt(i + 2) == 'b')) {
                return true;
            }
        }
        return false;
    }
}
