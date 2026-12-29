package Logic2;

public class makeBricksClass {
    public boolean makeBricks(int small, int big, int goal) {
        // think of what's not possible first since less cases
        // than what is possible.
        // not enough bricks case
        if(small + (big * 5) < goal) {
            return false;
        }
        // if there's not enough small bricks
        // Goal % 5 checks for what small bricks
        // will be needed to add up to goal
        else if(goal % 5 > small) {
            return false;
        }
        // All other cases true.
        return true;
    }
}
