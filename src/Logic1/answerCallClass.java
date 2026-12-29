package Logic1;

public class answerCallClass {
    public boolean answer(boolean isMorning, boolean isMom, boolean isAsleep) {
        if(isAsleep) {
            return false;
        }
        else if(isMom) {
            return true;
        }
        else if(isMorning) {
            return false;
        }
        return true;

    }
}
