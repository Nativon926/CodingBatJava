package Logic2;

public class makeChocolateClass {
    public static int makeChocolate(int small, int big, int goal) {
        // Check if it is possible for goal to be met with small and big
        if((small + (big * 5)) < goal) {
            return -1;
        }

        // See if there is enough small bars to reach the goal  after the
        // big bars are used
        if(small < goal % 5) {
            return -1;
        }

        while(goal - (big * 5) < 0) {
            big--;
        }

        return (goal - (big * 5));
    }
}
